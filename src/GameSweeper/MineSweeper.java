package GameSweeper;

import javax.swing.*;
import java.awt.*;

/**
 * @author jinhong
 * @date 2026/9/20 14:11
 * @description 扫雷游戏
 */
public class MineSweeper extends JPanel{
    public static int Thunder = -1;
    public int LINE = 18, X0 = 50, Y0 = 50, SIZE = 40;
    //创建二维数组
    public int[][] thunderArr = new int[LINE][LINE];
    public ImageIcon image = new ImageIcon("C:\\Users" +
            "\\lrlh8\\WorkBuddy\\2026-09-21" +
            "-12-24-46\\MineSweeper\\res\\bomb.png");
    public Graphics g;
    //8个方向的偏移量
    public static int[][] DIR = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1}, {0, 1},
            {1, -1}, {1, 0}, {1, 1},
    };
    //数字1~8对应的颜色
    public static Color[] NUMCOLORS = {
            new Color(0, 35, 210),
            new Color(15, 130, 0),
            new Color(210, 0, 0),
            new Color(84, 0, 130),
            new Color(130, 0, 0),
            new Color(0, 130, 130),
            new Color(0, 0, 0),
            new Color(105, 105, 105)
    };

    public void initUI() {
        setThunder();
        culculateThunder();
        //显示扫雷游戏的界面
        JFrame jf = new JFrame();
        // 窗口尺寸按雷区实算，不然右边的格子会被截掉（来源AI)
        jf.setSize(X0 * 2 + LINE * SIZE + 30, Y0 * 2 + LINE * SIZE + 60);
        jf.setTitle("扫雷游戏");
        jf.setDefaultCloseOperation(3);//退出进程
        jf.setLocationRelativeTo(null);
        setBackground(Color.GRAY);
        jf.add(this);//把"我自己"（当前）这个面板，塞进窗口里。
        jf.setVisible(true);//设置可见
        print();
    }

    //随机布雷方法setThunder
    public void setThunder() {
        int num = 0;
        //while循环控制设置雷的个数，将雷标记为-1
        while (num < LINE) {
            int x = (int) (Math.random() * LINE);
            int y = (int) (Math.random() * LINE);
            if (thunderArr[y][x] == -1) {
                continue;
            }
            thunderArr[y][x] = -1;
            num++;
        }
    }

    //计算8个方向雷的数目
    public void culculateThunder() {
        for (int i = 0; i < LINE; i++) {
            for (int j = 0; j < LINE; j++) {
                if (thunderArr[i][j] == Thunder) {
                    continue;
                }
                int count = 0;
                //增强数组（来源于AI)
                //把 DIR 里的东西一个一个拿出来，每拿出一个就塞进 d 里，然后执行一遍大括号里的代码。
                //ni、nj：当前点周围的格子
                for (int[] d : DIR) {
                    int ni = i + d[0];
                    int nj = j + d[1];
                    //边界判断
                    if (ni < 0 || ni >= LINE || nj < 0 || nj >= LINE) {
                        continue;//本轮到这里就结束，直接跳去下一个方向
                    }
                    if (thunderArr[ni][nj] == Thunder) {
                        count++;//如果遍历数组到周围发现有雷，计数器计数+1。
                    }
                }
                thunderArr[i][j]=count;//把刚算出来的结果存入数组。
            }
        }
    }

    //绘制区域
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGrid(g);//先调用画线的方法。
        //遍历整个雷区，有雷就画雷，没雷就打印数字。
        for (int i = 0; i < LINE; i++) {
            for (int j = 0; j < LINE; j++) {
                if (thunderArr[i][j] == Thunder) {
                    drawThunder(g, i, j);
                } else if (thunderArr[i][j] > 0) {
                    drawNumber(g, i, j, thunderArr[i][j]);
                }
            }
        }
    }

    //画网格线
    public void drawGrid(Graphics g) {
        g.setColor(Color.BLACK);
        //绘制网格（硬编码）
        for (int i = 0; i <= LINE; i++) {
            g.drawLine(X0, Y0 + i * SIZE, LINE  * SIZE + X0, Y0 + i * SIZE);//横线
            g.drawLine(X0 + i * SIZE, Y0, X0 + i * SIZE, LINE  * SIZE + Y0);//竖线
        }
    }

    //画雷
    public void drawThunder(Graphics g, int row, int column) {
        int gx = X0 + column * SIZE;//格子左上角x
        int gy = Y0 + row * SIZE;//格子左上角y
        g.drawImage(image.getImage(), gx, gy, SIZE, SIZE, null);

    }

    //绘制周围雷的个数
    public void drawNumber(Graphics g, int row, int column, int num) {
        g.setFont(new Font("Arial", Font.BOLD, 22));//设置字体
        g.setColor(NUMCOLORS[num - 1]);
        g.drawString(String.valueOf(num), X0 + column * SIZE + 14, Y0 + row * SIZE + 28);
    }

    //控制台打印
    public void print() {
        for (int i = 0; i < LINE; i++) {
            for (int j = 0; j < LINE; j++) {
                System.out.printf("%3d", thunderArr[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        //创建类的对象
        MineSweeper ms = new MineSweeper();
        ms.initUI();
    }
}
