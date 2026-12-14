package GameSweeper;
import javax.swing.*;
import java.awt.*;
/**
 * @author CHEN
 * @date 2026/9/19 16:16
 * @description 扫雷游戏
 * 所有的swing组件都有一个paint方法，绘制组件本身
 * 当改变窗体的状态(隐藏，改变大小)都会导致窗体上所有的组件重绘调用paint方法(组件重绘)
 * 1.继承绘制内容的组件类，重写方法该组件的paint方法，在paint方法绘制游戏内容
 */
public class M extends JPanel {
    public int LINE = 10, X0 = 50, Y0 = 50, SIZE = 40;
    //二维数组
    public int[][] thunderArr = new int[LINE-1][LINE-1];
    public Graphics g;
    public boolean start = true; //控制游戏的开始
    //显示扫雷游戏的界面
    public void initUI() {
        JFrame jf = new JFrame();
        jf.setSize(800, 800);
        jf.setTitle("扫雷游戏");
        jf.setDefaultCloseOperation(3);
        jf.setLocationRelativeTo(null);
        //绘制雷区的面板
        //this 表示苯类对象
        this.setBackground(Color.GREEN);
        jf.add(this, BorderLayout.CENTER);
        jf.setVisible(true);


// this.addMouseListener();
        //画笔
        g = this.getGraphics();
        // print();
    }
    //重写paint方法
    public void paint(Graphics g){
        //保留绘制组件的功能：调用父类方法
        super.paint(g);
        System.out.println("paint...");
        //网格:硬编码
        for (int i = 0; i < LINE; i++) {
            g.drawLine(X0, Y0 + i * 40, (LINE - 1) * SIZE + X0, Y0 + i * SIZE);
            g.drawLine(X0 + i * SIZE, Y0, X0 + i * SIZE, (LINE - 1) * SIZE + Y0);
        }
        if(start) {
            randomThunder();
            thunderNumber();
            start = false;
        }
        drawThunder(g);
    }
    //绘制地雷
    public void drawThunder(Graphics g) {
        for (int i = 0; i < thunderArr.length; i++) {
            for (int j = 0; j < thunderArr[0].length; j++) {
                if (thunderArr[i][j] != 0) {
                    //数字跟字符串拼接后能自动转成字符串
                    g.drawString(thunderArr[i][j]+"", j * SIZE + X0+SIZE/2, (i+1)
                            * SIZE + Y0-SIZE/2);
                }
                g.fillRect(j*SIZE+X0+1,i*SIZE+Y0+1,SIZE-2,SIZE-2);
            }
        }
    }
    //随机布雷：根据雷区大小定义二维数组，保存雷的数量
    public void randomThunder() {
        int num = 0;
        while (num < LINE) {
            //取随机数：
            int x = (int) (Math.random() * thunderArr.length);
            int y = (int) (Math.random() * thunderArr.length);
            if (thunderArr[y][x] != -1) {
                thunderArr[y][x] = -1; //表示当前位置有雷
                num++;
            }
        }
    }
    //遍历所有的地雷，周围设置数字
    public void thunderNumber() {
        for (int i = 0; i < thunderArr.length; i++) {
            for (int j = 0; j < thunderArr[0].length; j++) {
                if (thunderArr[i][j] == -1) { //有雷
                    markThunder(j, i);
                }
            }
        }
    }
    //在地雷周围设置对应数字
    // x y 是当前地雷的坐标值
    public void markThunder(int x, int y) {
        if (x + 1 < thunderArr.length) thunderArr[y][x + 1] += 1;
        if (x-1 >= 0) thunderArr[y][x - 1] += 1;
        if (y + 1 < thunderArr.length) thunderArr[y + 1][x] += 1;
        if (y - 1 >= 0) thunderArr[y - 1][x] += 1;
        if (y + 1 < thunderArr.length && x + 1 < thunderArr.length) thunderArr[y +
                1][x + 1] += 1;
        if (y - 1 >= 0 && x - 1 >= 0) thunderArr[y - 1][x - 1] += 1;
        if (y - 1 >= 0 && x + 1 < thunderArr.length) thunderArr[y - 1][x + 1] +=
                1;
        if (y + 1 < thunderArr.length && x - 1 >= 0) thunderArr[y + 1][x - 1] +=
                1;
    }
    public void print() {
        for (int i = 0; i < thunderArr.length; i++) {
            for (int j = 0; j < thunderArr[0].length; j++) {
                System.out.print(thunderArr[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        M ms = new M();
        ms.initUI();
    }
}