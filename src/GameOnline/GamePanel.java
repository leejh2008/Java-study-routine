package GameOnline;

import javax.swing.*;
import java.awt.*;

/**
 * @author jinhong
 * @date 2026/8/13 15:22
 * @description 棋盘面板（副本）。比原版多了：AI 提示红圈、双方计时
 */
public class GamePanel extends JPanel {
    public int X0 = 50, Y0 = 50, LINE = 15, SIZE = 50;
    public GameListener gamelistener;
    public Chess[] chessList;
    public ImageIcon image = new ImageIcon("C:\\Users\\lrlh8\\OneDrive\\图片\\Screenshots\\屏幕截图 2026-08-26 170714.png");

    //棋盘重绘
    public void paint(Graphics g) {
        super.paint(g);
        g.drawImage(image.getImage(), 0, 0, 900, 850, null);
        for (int i = 0; i < LINE; i++) {
            g.drawLine(X0, Y0 + SIZE * i, X0 + (LINE - 1) * SIZE, Y0 + SIZE * i);
            g.drawLine(X0 + SIZE * i, Y0, X0 + SIZE * i, Y0 + (LINE - 1) * SIZE);
        }

        //棋子重绘
        Chess chess = null;
        for (int i = 0; i < gamelistener.count; i++) {
            chess = chessList[i];
            // 联网后棋局数据可能被另一个线程同时修改，加个 null 判断防止空指针
            if (chess == null) {
                continue;
            }
            chess.drawChess(g);
        }

        // ==================== 画 AI 提示 ====================
        // hintVisible 为 true 时，在建议的落点画两个红圈
        if (gamelistener.hintVisible && gamelistener.hintX >= 0) {
            g.setColor(Color.RED);
            int hx = gamelistener.hintX * SIZE + X0;
            int hy = gamelistener.hintY * SIZE + Y0;
            g.drawOval(hx - 24, hy - 24, 48, 48);
            g.drawOval(hx - 20, hy - 20, 40, 40);
        }

        // ==================== ★新增：计时 ====================
        // 左边显示这一步已经想了多久，右边显示上一步用了多久
        g.setFont(new Font("微软雅黑", Font.BOLD, 22));
        g.setColor(new Color(60, 40, 20));
        long elapsed = 0;
        if (gamelistener.start) {
            elapsed = System.currentTimeMillis() - gamelistener.turnStart;
        }
        g.drawString("本步 " + oneDecimal(elapsed) + " 秒", X0, 32);
        g.drawString("上一步 " + oneDecimal(gamelistener.lastMoveMs) + " 秒", X0 + 320, 32);

        if (!gamelistener.start) {
            g.setColor(Color.RED);
            g.setFont(new Font("楷体", Font.BOLD, 70));
            if (gamelistener.gameState == 2) {
                g.drawString("黑棋认输，白棋胜利！", 60, 400);
            } else if (gamelistener.gameState == 1) {
                g.drawString("白棋认输，黑棋胜利！", 60, 400);
            } else {
                if (chess != null) {
                    Chess last = gamelistener.chessList[gamelistener.count - 1];//拿到最后落下的棋子
                    if (last.color == Color.WHITE) {
                        g.drawString("白棋赢！", 300, 400);
                    } else if (chess.color == Color.BLACK) {
                        g.drawString("黑棋赢！", 300, 400);
                    }
                }
            }
        }
    }

    // 毫秒转成"秒"，保留一位小数（不用 String.format，直接算，避免你还要去记格式化语法）
    public String oneDecimal(long ms) {
        double s = ms / 1000.0;
        int n = (int) (s * 10);   // 放大 10 倍取整，比如 5.23 秒 → 52
        int intPart = n / 10;     // 整数部分：5
        int decPart = n % 10;     // 小数部分：2
        return intPart + "." + decPart;
    }
}
