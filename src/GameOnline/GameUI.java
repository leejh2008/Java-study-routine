package GameOnline;

import javax.swing.*;
import java.awt.*;

/**
 * @author jinhong
 * @date 2026/8/12 21:27
 * @description 游戏窗口（副本）。★改动：功能按钮多了【联网对弈】【我要提示】
 */
public class GameUI {
    public GamePanel chessPanel;
    public JFrame jf;

    public void initUI() {
        //显示游戏界面
        jf = new JFrame();
        jf.setSize(900, 850);
        jf.setTitle("五子棋游戏（联网版）");
        jf.setLocationRelativeTo(null);//窗口居中显示
        jf.setDefaultCloseOperation(3);//关闭窗口，退出进程

        //设置功能按钮面板
        JPanel eastPanel = new JPanel();
        // ★微改：80 改 110，不然"联网对弈"这四个字放不下
        eastPanel.setPreferredSize(new Dimension(110, 0));
        jf.add(eastPanel, BorderLayout.EAST);
        GameListener listener = new GameListener();
        //功能按钮
        // ★改动：数组里加了两个按钮。监听器里按按钮文字（ActionCommand）分发，加新按钮只要改这里
        String[] arr = {"开始", "复盘", "悔棋", "认输", "联网对弈", "我要提示"};
        for (int i = 0; i < arr.length; i++) {
            JButton jbu = new JButton(arr[i]);
            eastPanel.add(jbu);
            jbu.addActionListener(listener);
        }

        GamePanel drawPanel = new GamePanel();

        jf.add(drawPanel, BorderLayout.CENTER);
        //设置可看见
        jf.setVisible(true);
        Graphics g = drawPanel.getGraphics();
        drawPanel.addMouseListener(listener);
        listener.gr = g;
        //将监听器传入窗口和棋盘
        listener.frame = jf;
        listener.panel = drawPanel;
        drawPanel.gamelistener = listener;
        drawPanel.chessList = listener.chessList;
        // ★新增：启动计时刷新，棋盘上的"本步 x.x 秒"才会走动
        listener.startClock();
    }

    public static void main(String[] args) {
        GameUI ui = new GameUI();
        ui.initUI();
    }
}
