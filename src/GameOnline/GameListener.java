package GameOnline;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * @author jinhong
 * @date 2026/8/12 21:27
 * @description 五子棋监听器（副本）
 *              原单机逻辑全部保留，在此基础上加了：联网对弈、AI 提示、双方向提示申请、计时
 */
public class GameListener extends MouseAdapter implements ActionListener {
    public Graphics gr;//画笔
    public int count = 0;//添加计数器
    public int X0 = 50, Y0 = 50, LINE = 15, SIZE = 50, CHESS = 50;//定义初始变量
    public int chessX, chessY;//行，列
    public Color color;
    public JFrame frame;//接收窗口
    public GamePanel panel;//接收棋盘面板
    public String name;
    public int[][] chessArr = new int[LINE][LINE];//定义二维数组保存棋子颜色
    public Chess[] chessList = new Chess[LINE * LINE];//保存棋子对象
    public int chessindex = 0;
    public boolean start = false;
    public int gameState = 0;//0为正常对局，1为白认输，2为黑认输

    // ==================== 联网 & 提示相关变量 ====================
    public NetServer netServer = null;//房间服务器。null 表示没收房间，就是原来的单机模式
    public int hintX = -1, hintY = -1;//AI 建议的落点，-1 表示没有提示
    public boolean hintVisible = false;//是否在棋盘上画提示圈
    public boolean hintRequest = false;//本机发出的提示申请，正等网页那边确认
    public int hintReqId = 0;//申请编号。网页靠它区分"新的申请"和"同一条申请"，避免反复弹窗

    // ==================== ★新增：计时 ====================
    public long turnStart = System.currentTimeMillis();//本步开始的时刻
    public int lastMoveMs = 0;//上一步花了多少毫秒
    private Timer clock;//每 500 毫秒刷新一次棋盘，让计时数字动起来

    // ==================== ★新增：网页那头发来的提示申请 ====================
    public int guestHintReqId = 0;//网页申请的编号
    public String notice = "";//要提示给网页的一句话（比如"对方拒绝了提示申请"）
    public int noticeId = 0;

    // ★新增：需要在窗口出来后调用一次，启动计时刷新
    public void startClock() {
        clock = new Timer(500, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (panel != null && start) {
                    panel.repaint();
                }
            }
        });
        clock.start();
    }

    public void actionPerformed(ActionEvent e) {
        String name = e.getActionCommand();
        System.out.println("点击按钮！name=" + name);
        switch (name) {
            case "开始":
                startGame();
                break;
            case "悔棋":
                undo();
                break;
            case "复盘":
                //按顺序备份所有棋子的数据
                if (count <= 0) {
                    return;
                }
                Chess[] copyArr = new Chess[count];
                for (int i = 0; i < count; i++) {
                    copyArr[i] = chessList[i];
                }
                //清空棋盘上的数据
                for (int i = 0; i < chessList.length; i++) {
                    chessList[i] = null;
                }
                count = 0;
                //按顺序将棋子再画一遍
                panel.paint(gr);
                for (int i = 0; i < copyArr.length; i++) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException a) {
                        throw new RuntimeException(a);
                    }
                    Chess h = copyArr[i];
                    h.drawChess(gr);
                }
                break;
            case "认输":
                resignByHost();
                break;
            case "联网对弈":
                openRoom();
                break;
            case "我要提示":
                if (!start) {
                    return;
                }
                askHint();
                break;
        }
    }

    // ==================== 悔棋（本机和网页共用） ====================
    // 返回 false 表示没有棋子可悔
    public synchronized boolean undo() {
        if (count <= 0) {
            return false;
        }
        count--;
        Chess c = chessList[count];
        if (c != null) {
            chessArr[c.y][c.x] = 0;
        }
        chessList[count] = null;
        clearHint();
        // 万一之前已经分出胜负（start=false），悔棋后恢复对局，不然网页点不动
        start = true;
        gameState = 0;
        turnStart = System.currentTimeMillis();
        if (panel != null) {
            panel.repaint();
        }
        return true;
    }

    // ==================== 认输：本机（白棋） ====================
    public synchronized void resignByHost() {
        if (!start) {
            return;
        }
        start = false;
        gameState = 1;//白认输
        if (panel != null) {
            panel.repaint();
        }
    }

    // ==================== 认输：网页那边（黑棋） ====================
    public synchronized void resignByGuest() {
        if (!start) {
            return;
        }
        start = false;
        gameState = 2;//黑认输
        if (panel != null) {
            panel.repaint();
        }
    }

    // ==================== 开房间 ====================
    // 点"联网对弈"后启动内置服务器，把网址发给对方，对方浏览器打开就能下
    public void openRoom() {
        if (netServer != null && netServer.isRunning()) {
            JOptionPane.showMessageDialog(frame, "房间已经开着了，把网址发给对方就行：\n\n" + netServer.getUrl());
            return;
        }
        NetServer server = new NetServer(this);
        if (server.start()) {
            netServer = server;
            JOptionPane.showMessageDialog(frame,
                    "房间创建成功！把这个网址发给对方：\n\n" + server.getUrl()
                            + "\n\n对方用浏览器（手机、电脑都行）打开网址，\n点【开始游戏】就能和你下。\n"
                            + "注意：两台设备要连同一个 WiFi / 局域网。");
        } else {
            JOptionPane.showMessageDialog(frame,
                    "开房间失败：8080~8090 端口都被占用了。\n把占端口的程序关掉再试。",
                    "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ==================== 本机点"我要提示" ====================
    // 联网模式：把申请发给对方，由对方在网页上点同意/拒绝
    // 单机模式：直接弹窗，让坐对面的那个人点
    public void askHint() {
        if (netServer != null && netServer.isRunning()) {
            hintReqId = hintReqId + 1;
            hintRequest = true;
            JOptionPane.showMessageDialog(frame, "提示申请已发给对方，\n等对方在网页上点【同意】……");
            return;
        }
        int r = JOptionPane.showConfirmDialog(frame,
                "使用 AI 提示需要对方同意。\n请对方确认：是否同意？",
                "提示申请", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            showHint(2);
        }
    }

    // ==================== ★新增：网页那头申请提示，这台电脑弹窗确认 ====================
    public void askHostForGuestHint() {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                if (!start) {
                    return;
                }
                int r = JOptionPane.showConfirmDialog(frame,
                        "对方（黑棋）申请使用 AI 提示，是否同意？",
                        "提示申请", JOptionPane.YES_NO_OPTION);
                if (r == JOptionPane.YES_OPTION) {
                    showHint(1);//给黑棋算
                } else {
                    setNotice("对方拒绝了你的提示申请");
                }
            }
        });
    }

    // ==================== 算出并显示提示 ====================
    // color：1 黑，2 白。只在棋盘上画红圈，不自动落子
    public synchronized void showHint(int color) {
        hintRequest = false;
        int[] p = AiHint.findBest(chessArr, color);
        if (p == null) {
            return;
        }
        hintX = p[0];
        hintY = p[1];
        hintVisible = true;
        if (panel != null) {
            panel.repaint();
        }
    }

    // ==================== 网页那头拒绝了本机的提示申请 ====================
    public synchronized void hintRejected() {
        hintRequest = false;
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JOptionPane.showMessageDialog(frame, "对方拒绝了提示申请。", "提示", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    // ==================== 给网页发一条提示消息 ====================
    public synchronized void setNotice(String msg) {
        notice = msg;
        noticeId = noticeId + 1;
    }

    // ==================== 清提示 ====================
    public void clearHint() {
        hintVisible = false;
        hintX = -1;
        hintY = -1;
    }

    // ==================== 开始/重开一局 ====================
    // 本机按钮和网页的【开始游戏】都调这个方法，保证两边状态一致
    public synchronized void startGame() {
        start = true;
        gameState = 0;
        count = 0;
        for (int i = 0; i < LINE; i++) {
            for (int j = 0; j < LINE; j++) {
                chessArr[i][j] = 0;
            }
        }
        for (int i = 0; i < chessList.length; i++) {
            chessList[i] = null;
        }
        clearHint();
        hintRequest = false;
        turnStart = System.currentTimeMillis();
        lastMoveMs = 0;
        if (panel != null) {
            panel.repaint();
        }
    }

    // ==================== 落子（本机和网页共用） ====================
    // fromRemote = true 表示这一手是对方从网页点下来的
    public synchronized boolean placeStone(int x, int y, boolean fromRemote) {
        if (!start) {
            return false;
        }
        if (x < 0 || x >= LINE || y < 0 || y >= LINE) {
            return false;
        }
        if (chessArr[y][x] != 0) {
            System.out.println("该位置已经落子");
            return false;
        }
        // 联网模式下要分先后手：偶数手是白棋（本机），奇数手是黑棋（对方）
        boolean online = (netServer != null && netServer.isRunning());
        if (online) {
            if (fromRemote && count % 2 == 0) {
                return false;//还没轮到对方
            }
            if (!fromRemote && count % 2 == 1) {
                return false;//还没轮到自己
            }
        }

        chessX = x;
        chessY = y;
        if (count % 2 == 1) {
            color = Color.BLACK;
            chessArr[y][x] = 1;
        } else {
            color = Color.WHITE;
            chessArr[y][x] = 2;
        }

        Chess chess = new Chess(color, x, y);
        chessList[count] = chess;
        count++;
        chessindex++;

        // 落子后清掉旧提示，并把计时归零重新开始
        clearHint();
        long now = System.currentTimeMillis();
        lastMoveMs = (int) (now - turnStart);
        turnStart = now;

        if (isWin() >= 5) {
            start = false;
        }
        if (panel != null) {
            panel.repaint();
        }
        return true;
    }

    public void mouseClicked(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        System.out.println("点击");
        if ((x - X0) % SIZE > SIZE / 2) {
            chessX = (x - X0) / SIZE + 1;
        } else {
            chessX = (x - X0) / SIZE;
        }
        if ((y - Y0) % SIZE > SIZE / 2) {
            chessY = (y - Y0) / SIZE + 1;
        } else {
            chessY = (y - Y0) / SIZE;
        }
        if (!start) {
            return;
        }
        System.out.println("chessX=" + chessX + "chessY=" + chessY);
        // 原来这里直接落子，现在统一交给 placeStone()，
        // 好处是鼠标点击和网页发来的落子走同一套逻辑，联网才不会乱
        placeStone(chessX, chessY, false);
    }

    public void drawString() {
    }

    public int isWin() {
        int c = 0;
        //向左
        for (int i = chessX; i >= 0; i--) {
            if (chessArr[chessY][chessX] == chessArr[chessY][i]) {
                c++;
            } else break;
        }
        //向右
        for (int i = chessX + 1; i < chessArr.length; i++) {
            if (chessArr[chessY][chessX] == chessArr[chessY][i]) {
                c++;
            } else break;
        }
        if (c >= 5) {
            return c;
        }
        c = 0;

        //上
        for (int i = chessY; i >= 0; i--) {
            if (chessArr[chessY][chessX] == chessArr[i][chessX]) {
                c++;
            } else break;
        }
        //下
        for (int i = chessY + 1; i < chessArr.length; i++) {
            if (chessArr[chessY][chessX] == chessArr[i][chessX]) {
                c++;
            } else break;
        }
        if (c >= 5) {
            return c;
        }
        c = 0;

        //右下
        for (int i = chessX, j = chessY; i < chessArr.length && j < chessArr.length; j++, i++) {
            if (chessArr[chessY][chessX] == chessArr[j][i]) {
                c++;
            } else break;
        }
        //左上
        for (int i = chessX - 1, j = chessY - 1; i >= 0 && j >= 0; j--, i--) {
            if (chessArr[chessY][chessX] == chessArr[j][i]) {
                c++;
            } else break;
        }
        if (c >= 5) {
            return c;
        }
        c = 0;

        //右上
        for (int i = chessX, j = chessY; i < chessArr.length && j >= 0; j--, i++) {
            if (chessArr[chessY][chessX] == chessArr[j][i]) {
                c++;
            } else break;
        }
        //左下
        for (int i = chessX - 1, j = chessY + 1; j < chessArr.length && i >= 0; j++, i--) {
            if (chessArr[chessY][chessX] == chessArr[j][i]) {
                c++;
            } else break;
        }
        if (c >= 5) {
            return c;
        }
        return c;
    }
}
