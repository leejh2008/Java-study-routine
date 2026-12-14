package GameOnline;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.awt.Color;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.concurrent.Executors;

/**
 * @author jinhong
 * @date 2026/12/2
 * @description 联网对弈服务器
 *
 * 原理：在游戏程序里开一个"迷你网站"（JDK 自带的 HttpServer），
 * 对方用浏览器打开网址就能看到棋盘、直接下棋，不需要装 Java。
 *
 * 网址接口：
 *   GET /                         -> 对方的网页棋盘
 *   GET /state                    -> 当前棋局状态（JSON，网页每 0.5 秒来问一次）
 *   GET /start                    -> 开始游戏
 *   GET /move?x=3&y=5             -> 落子
 *   GET /undo                     -> 悔棋
 *   GET /resign                   -> 认输
 *   GET /hint-request             -> 网页申请 AI 提示
 *   GET /hint-response?agree=1|0  -> 网页答复本机的提示申请
 */
public class NetServer {
    private HttpServer server = null;
    private GameListener listener;
    private int port = 8080;
    private boolean running = false;

    public NetServer(GameListener listener) {
        this.listener = listener;
    }

    public boolean isRunning() {
        return running;
    }

    // 启动服务器。8080 被占了就往后试到 8090
    public boolean start() {
        for (int p = 8080; p <= 8090; p++) {
            try {
                server = HttpServer.create(new InetSocketAddress(p), 0);
                port = p;
                server.createContext("/", new Router());
                server.setExecutor(Executors.newFixedThreadPool(4));
                server.start();
                running = true;
                System.out.println("联网对弈已启动：" + getUrl());
                return true;
            } catch (IOException e) {
                // 这个端口被占用，换下一个继续试
            }
        }
        return false;
    }

    // 拼出给对方访问的网址（用本机局域网 IP，同一 WiFi 下能直接打开）
    public String getUrl() {
        return "http://" + findLanIp() + ":" + port;
    }

    private String findLanIp() {
        String backup = null;
        try {
            Enumeration<NetworkInterface> nis = NetworkInterface.getNetworkInterfaces();
            while (nis.hasMoreElements()) {
                NetworkInterface ni = nis.nextElement();
                if (!ni.isUp() || ni.isLoopback()) {
                    continue;
                }
                Enumeration<InetAddress> addrs = ni.getInetAddresses();
                while (addrs.hasMoreElements()) {
                    InetAddress a = addrs.nextElement();
                    if (a instanceof Inet4Address && !a.isLoopbackAddress()) {
                        if (a.isSiteLocalAddress()) {
                            return a.getHostAddress();
                        }
                        if (backup == null) {
                            backup = a.getHostAddress();
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (backup != null) {
            return backup;
        }
        return "127.0.0.1";
    }

    // ==================== 请求路由 ====================
    class Router implements HttpHandler {
        public void handle(HttpExchange ex) throws IOException {
            String path = ex.getRequestURI().getPath();
            String query = ex.getRequestURI().getQuery();
            try {
                if (path.equals("/")) {
                    send(ex, PAGE, "text/html");
                } else if (path.equals("/state")) {
                    send(ex, stateJson(), "application/json");
                } else if (path.equals("/start")) {
                    listener.startGame();
                    send(ex, "ok", "text/plain");
                } else if (path.equals("/move")) {
                    handleMove(query);
                    send(ex, "ok", "text/plain");
                } else if (path.equals("/undo")) {
                    listener.undo();
                    send(ex, "ok", "text/plain");
                } else if (path.equals("/resign")) {
                    listener.resignByGuest();
                    send(ex, "ok", "text/plain");
                } else if (path.equals("/hint-request")) {
                    listener.askHostForGuestHint();
                    send(ex, "ok", "text/plain");
                } else if (path.equals("/hint-response")) {
                    handleHintResponse(query);
                    send(ex, "ok", "text/plain");
                } else {
                    send(ex, "404", "text/plain");
                }
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    send(ex, "error", "text/plain");
                } catch (IOException ignored) {
                }
            }
        }
    }

    // 处理落子：/move?x=3&y=5
    private void handleMove(String query) {
        if (query == null) {
            return;
        }
        int x = readInt(query, "x", -1);
        int y = readInt(query, "y", -1);
        if (x < 0 || y < 0) {
            return;
        }
        listener.placeStone(x, y, true);
    }

    // 处理提示答复：/hint-response?agree=1
    private void handleHintResponse(String query) {
        if (query == null) {
            return;
        }
        int agree = readInt(query, "agree", 0);
        if (agree == 1) {
            listener.showHint(2);//本机是白棋
        } else {
            listener.hintRejected();
        }
    }

    // 从 "x=3&y=5" 这样的字符串里取整数
    private int readInt(String query, String key, int def) {
        String[] parts = query.split("&");
        for (int i = 0; i < parts.length; i++) {
            String[] kv = parts[i].split("=");
            if (kv.length == 2 && kv[0].equals(key)) {
                try {
                    return Integer.parseInt(kv[1]);
                } catch (NumberFormatException e) {
                    return def;
                }
            }
        }
        return def;
    }

    // ==================== 棋局状态 -> JSON ====================
    // 网页每 0.5 秒来拿一次，靠它更新棋盘、判断谁该走、计时、提示消息
    private String stateJson() {
        StringBuilder sb = new StringBuilder();
        synchronized (listener) {
            long now = System.currentTimeMillis();
            sb.append("{\"started\":").append(listener.start);
            sb.append(",\"count\":").append(listener.count);
            sb.append(",\"hintRequest\":").append(listener.hintRequest);
            sb.append(",\"hintReqId\":").append(listener.hintReqId);
            sb.append(",\"hintVisible\":").append(listener.hintVisible);
            sb.append(",\"hintX\":").append(listener.hintX);
            sb.append(",\"hintY\":").append(listener.hintY);
            sb.append(",\"gameState\":").append(listener.gameState);
            sb.append(",\"turnStart\":").append(listener.turnStart);
            sb.append(",\"lastMoveMs\":").append(listener.lastMoveMs);
            sb.append(",\"now\":").append(now);
            sb.append(",\"noticeId\":").append(listener.noticeId);
            sb.append(",\"notice\":\"").append(escape(listener.notice)).append("\"");
            sb.append(",\"moves\":[");
            for (int i = 0; i < listener.count; i++) {
                Chess c = listener.chessList[i];
                if (c == null) {
                    continue;
                }
                if (i > 0) {
                    sb.append(",");
                }
                int v;
                if (c.color == Color.BLACK) {
                    v = 1;
                } else {
                    v = 2;
                }
                sb.append("[").append(c.x).append(",").append(c.y).append(",").append(v).append("]");
            }
            sb.append("]}");
        }
        return sb.toString();
    }

    // 把可能破坏 JSON 的字符处理掉
    private String escape(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    // 统一的回复方法
    private void send(HttpExchange ex, String body, String type) throws IOException {
        byte[] data = body.getBytes("UTF-8");
        ex.getResponseHeaders().set("Content-Type", type + "; charset=utf-8");
        ex.sendResponseHeaders(200, data.length);
        OutputStream os = ex.getResponseBody();
        os.write(data);
        os.close();
    }

    // ==================== 对方的网页 ====================
    // 为了不跟 Java 的双引号打架，网页里的属性全部用单引号，JS 字符串也用单引号
    private static final String PAGE = String.join("\n", new String[]{
            "<!DOCTYPE html>",
            "<html lang='zh-CN'>",
            "<head>",
            "<meta charset='UTF-8'>",
            "<meta name='viewport' content='width=device-width,initial-scale=1,viewport-fit=cover'>",
            "<meta name='theme-color' content='#f5f1e8'>",
            "<title>五子棋 · 联机对局</title>",
            "<style>",
            "*{box-sizing:border-box;margin:0;padding:0;-webkit-tap-highlight-color:transparent}",
            "html,body{height:100%}",
            "body{font-family:-apple-system,'PingFang SC','Microsoft YaHei',sans-serif;background:#f5f1e8;color:#2b211a;",
            "  display:flex;flex-direction:column;align-items:center;justify-content:flex-start;",
            "  padding:10px 10px calc(10px + env(safe-area-inset-bottom));gap:8px;min-height:100vh}",
            "header{width:100%;max-width:600px;display:flex;align-items:baseline;justify-content:space-between;gap:8px}",
            "h1{font-size:17px;font-weight:600;letter-spacing:.5px}",
            "#status{font-size:12px;color:#7a6350;text-align:right;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;max-width:62%}",
            ".clockbar{width:100%;max-width:600px;display:grid;grid-template-columns:1fr 1fr;gap:8px}",
            ".card{background:#fffdf8;border:1px solid #e6dcc9;border-radius:12px;padding:6px 10px;display:flex;",
            "  align-items:baseline;justify-content:space-between;box-shadow:0 1px 3px rgba(90,60,30,.06)}",
            ".card .k{font-size:12px;color:#8a735c}",
            ".card .v{font-size:19px;font-weight:600;font-variant-numeric:tabular-nums;color:#3d2b1f}",
            ".card.active{border-color:#c9a06a;background:#fff8ea}",
            "canvas{display:block;border-radius:12px;box-shadow:0 6px 20px rgba(80,50,20,.22);",
            "  width:100%;max-width:600px;height:auto;touch-action:manipulation}",
            ".pad{width:100%;max-width:600px;display:grid;grid-template-columns:1fr 1fr;gap:8px}",
            ".pad button{height:46px;border-radius:12px;font-size:15px;font-weight:500;",
            "  background:#fffdf8;color:#3d2b1f;border:1px solid #e0d3bd;cursor:pointer;",
            "  transition:transform .06s ease,background .15s}",
            ".pad button:active{transform:scale(.97);background:#f3ead9}",
            ".pad button.primary{background:#3d2b1f;color:#fff;border-color:#3d2b1f}",
            ".pad button.wide{grid-column:1 / -1}",
            ".pad button.danger{color:#a33}",
            ".mask{position:fixed;top:0;left:0;right:0;bottom:0;background:rgba(0,0,0,.45);display:none;",
            "  align-items:center;justify-content:center;padding:20px;z-index:9}",
            ".mask.show{display:flex}",
            ".dialog{background:#fff;border-radius:16px;padding:24px 20px;width:100%;max-width:320px;",
            "  text-align:center;box-shadow:0 16px 48px rgba(0,0,0,.25)}",
            ".dialog p{font-size:15px;color:#333;line-height:1.7;margin-bottom:20px}",
            ".btns{display:flex;gap:10px}",
            ".btns button{flex:1;height:44px;border:none;border-radius:10px;font-size:15px;cursor:pointer}",
            "#agree{background:#2f7d4f;color:#fff}",
            "#deny{background:#eee;color:#444}",
            "#toast{position:fixed;left:50%;bottom:28px;transform:translateX(-50%);background:rgba(40,30,22,.92);",
            "  color:#fff;font-size:13px;padding:10px 16px;border-radius:20px;opacity:0;pointer-events:none;",
            "  transition:opacity .25s;z-index:20;max-width:80vw;text-align:center}",
            "#toast.show{opacity:1}",
            "</style>",
            "</head>",
            "<body>",
            "<header>",
            "  <h1>五子棋 · 联机对局</h1>",
            "  <div id='status'>连接中…</div>",
            "</header>",
            "<div class='clockbar'>",
            "  <div class='card' id='cardNow'><span class='k'>本步</span><span class='v' id='clock'>0.0s</span></div>",
            "  <div class='card'><span class='k'>上一步</span><span class='v' id='last'>0.0s</span></div>",
            "</div>",
            "<canvas id='board' width='600' height='600'></canvas>",
            "<div class='pad'>",
            "  <button id='btnStart' class='primary'>开始游戏</button>",
            "  <button id='btnUndo'>悔棋</button>",
            "  <button id='btnResign' class='danger'>认输</button>",
            "  <button id='btnReplay'>复盘</button>",
            "  <button id='btnHint' class='wide'>我要提示</button>",
            "</div>",
            "<div class='mask' id='hintMask'>",
            "  <div class='dialog'>",
            "    <p>对方申请使用 <b>AI 提示</b><br>是否同意？</p>",
            "    <div class='btns'>",
            "      <button id='agree'>同意</button>",
            "      <button id='deny'>拒绝</button>",
            "    </div>",
            "  </div>",
            "</div>",
            "<div id='toast'></div>",
            "<script>",
            "var M=34, CELL=38, N=15;",
            "var cv=document.getElementById('board');",
            "var ctx=cv.getContext('2d');",
            "var S={started:false,count:0,moves:[],hintVisible:false,hintX:-1,hintY:-1,hintRequest:false,hintReqId:0,turnStart:0,lastMoveMs:0,now:0,noticeId:0,notice:''};",
            "var shownReqId=-1, shownNoticeId=0, offset=0;",
            "var replaying=false, replayMoves=[];",
            "function px(i){return M+i*CELL}",
            "function fmt(ms){ if(ms<0)ms=0; return (ms/1000).toFixed(1)+'s' }",
            "function stone(x,y,c){",
            "  var cx=px(x), cy=px(y), r=16;",
            "  ctx.beginPath();ctx.arc(cx,cy,r,0,Math.PI*2);",
            "  ctx.fillStyle=(c===1)?'#1c1c1c':'#faf7ef';",
            "  ctx.shadowColor='rgba(0,0,0,.35)';ctx.shadowBlur=6;ctx.shadowOffsetY=2;",
            "  ctx.fill();ctx.shadowColor='transparent';ctx.shadowBlur=0;ctx.shadowOffsetY=0;",
            "  if(c===2){ctx.strokeStyle='rgba(120,110,95,.6)';ctx.lineWidth=1;ctx.stroke()}",
            "}",
            "function draw(){",
            "  ctx.clearRect(0,0,600,600);",
            "  var g=ctx.createLinearGradient(0,0,600,600);",
            "  g.addColorStop(0,'#eed7ab');g.addColorStop(1,'#e0bd85');",
            "  ctx.fillStyle=g;ctx.fillRect(0,0,600,600);",
            "  ctx.strokeStyle='rgba(90,60,30,.55)';ctx.lineWidth=1;",
            "  for(var i=0;i<N;i++){",
            "    ctx.beginPath();ctx.moveTo(px(0),px(i));ctx.lineTo(px(N-1),px(i));ctx.stroke();",
            "    ctx.beginPath();ctx.moveTo(px(i),px(0));ctx.lineTo(px(i),px(N-1));ctx.stroke();",
            "  }",
            "  var stars=[[3,3],[11,3],[3,11],[11,11],[7,7]];",
            "  ctx.fillStyle='rgba(70,45,20,.75)';",
            "  for(var k=0;k<stars.length;k++){ctx.beginPath();ctx.arc(px(stars[k][0]),px(stars[k][1]),3,0,Math.PI*2);ctx.fill()}",
            "  var list=replaying?replayMoves:S.moves;",
            "  for(var m=0;m<list.length;m++){stone(list[m][0],list[m][1],list[m][2])}",
            "  if(!replaying&&S.hintVisible&&S.hintX>=0){",
            "    ctx.beginPath();ctx.arc(px(S.hintX),px(S.hintY),20,0,Math.PI*2);",
            "    ctx.strokeStyle='#e63946';ctx.lineWidth=3;ctx.stroke();",
            "  }",
            "}",
            "function statusText(){",
            "  if(!S.started){return S.count>0?'本局已结束':'等待开始'}",
            "  if(S.count%2===0){return '对方思考中…'}",
            "  return '轮到你（黑棋）';",
            "}",
            "function toast(msg){",
            "  var t=document.getElementById('toast');",
            "  t.textContent=msg;t.classList.add('show');",
            "  setTimeout(function(){t.classList.remove('show')},2600);",
            "}",
            "function poll(){",
            "  fetch('/state').then(function(r){return r.json()}).then(function(s){",
            "    S=s;",
            "    offset=S.now-Date.now();",
            "    document.getElementById('status').textContent=statusText();",
            "    document.getElementById('btnStart').textContent=S.started?'重新开始':'开始游戏';",
            "    document.getElementById('last').textContent=fmt(S.lastMoveMs);",
            "    document.getElementById('cardNow').className=S.started?'card active':'card';",
            "    draw();",
            "    if(S.noticeId!==shownNoticeId&&S.notice){shownNoticeId=S.noticeId;toast(S.notice)}",
            "    if(S.hintRequest&&S.hintReqId!==shownReqId){",
            "      shownReqId=S.hintReqId;",
            "      document.getElementById('hintMask').classList.add('show');",
            "    }",
            "  }).catch(function(){document.getElementById('status').textContent='连接已断开'});",
            "}",
            "setInterval(poll,500);poll();",
            "setInterval(function(){",
            "  var el=document.getElementById('clock');",
            "  if(!S.started){el.textContent='—';return}",
            "  el.textContent=fmt(Date.now()+offset-S.turnStart);",
            "},100);",
            "cv.addEventListener('click',function(e){",
            "  if(replaying||!S.started)return;",
            "  if(S.count%2===0)return;",
            "  var rect=cv.getBoundingClientRect();",
            "  var sx=600/rect.width, sy=600/rect.height;",
            "  var x=(e.clientX-rect.left)*sx, y=(e.clientY-rect.top)*sy;",
            "  var gx=Math.round((x-M)/CELL), gy=Math.round((y-M)/CELL);",
            "  if(gx<0||gx>14||gy<0||gy>14)return;",
            "  fetch('/move?x='+gx+'&y='+gy).then(function(){poll()});",
            "});",
            "document.getElementById('btnStart').onclick=function(){fetch('/start').then(function(){poll()})};",
            "document.getElementById('btnUndo').onclick=function(){fetch('/undo').then(function(){poll()})};",
            "document.getElementById('btnResign').onclick=function(){",
            "  if(!S.started)return;",
            "  if(confirm('确定认输？')){fetch('/resign').then(function(){poll()})}",
            "};",
            "document.getElementById('btnHint').onclick=function(){",
            "  if(!S.started)return;",
            "  fetch('/hint-request');",
            "  toast('提示申请已发出，等对方同意');",
            "};",
            "document.getElementById('btnReplay').onclick=function(){",
            "  if(replaying||S.moves.length===0)return;",
            "  replaying=true;replayMoves=[];draw();",
            "  var all=S.moves.slice(), i=0;",
            "  var timer=setInterval(function(){",
            "    if(i>=all.length){clearInterval(timer);replaying=false;draw();return}",
            "    replayMoves.push(all[i]);i++;draw();",
            "  },650);",
            "};",
            "document.getElementById('agree').onclick=function(){",
            "  document.getElementById('hintMask').classList.remove('show');",
            "  fetch('/hint-response?agree=1');",
            "};",
            "document.getElementById('deny').onclick=function(){",
            "  document.getElementById('hintMask').classList.remove('show');",
            "  fetch('/hint-response?agree=0');",
            "};",
            "</script>",
            "</body>",
            "</html>"
    });
}
