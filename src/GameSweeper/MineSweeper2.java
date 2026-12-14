package GameSweeper;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/**
 * @author jinhong
 * @date 2026/9/20 14:11
 * @description 扫雷游戏
 */
public class MineSweeper2 extends JPanel{
    public int LINE = 5, X0 = 50, Y0 = 50, SIZE = 37;
    public static int THUNDER=-1;
    //创建二维数组
    public int[][] thunderArr = new int[LINE][LINE];
    public boolean[][]isOpen=new boolean[LINE][LINE];//这格是否翻开
    public boolean[][]isFlag=new boolean[LINE][LINE];//这格是否插旗
    public boolean gameover=false;
    public boolean win=false;
    public int openCount=0;
    public ImageIcon image = new ImageIcon("C:\\Users" +
            "\\lrlh8\\WorkBuddy\\2026-09-21" +
            "-12-24-46\\MineSweeper\\res\\bomb.png");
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
    public boolean start=true;
    public void initUI() {
        //显示扫雷游戏的界面
        JFrame jf = new JFrame();
        // 窗口尺寸按雷区实算，不然右边的格子会被截掉（来源AI)
        jf.setSize(800,800);
        jf.setTitle("扫雷游戏");
        jf.setDefaultCloseOperation(3);//退出进程
        jf.setLocationRelativeTo(null);
        this.setBackground(Color.GRAY);//把"我自己"（当前）这个面板，塞进窗口里。
        jf.add(this,BorderLayout.CENTER);
        this.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {
               handleMouse(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }
        });
        jf.setVisible(true);//设置可见
    }
    //绘制区域
    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(new Color(230,230,230));
        for(int i=0;i<LINE;i++){
            for (int j=0;j<LINE;j++){
                if(isOpen[i][j]){
                    g.fillRect(X0+j*SIZE,Y0+i*SIZE,SIZE,SIZE);
                }
            }
        }

        //先画线
        for (int i = 0; i <= LINE; i++) {
            g.drawLine(X0, Y0 + i * SIZE, LINE  * SIZE + X0, Y0 + i * SIZE);//横线
            g.drawLine(X0 + i * SIZE, Y0, X0 + i * SIZE, LINE  * SIZE + Y0);//竖线
        }
        if(start){
            setThunder();
            thunderNumber();
            print();
            start=false;
        }
        for (int i=0;i<LINE;i++){
            for(int j=0;j<LINE;j++){
                if(isFlag[i][j]) {
                    drawFlag(g, i, j);
                }else if (isOpen[i][j]) {
                    if (thunderArr[i][j] == THUNDER) {
                        drawThunder(g, i, j);
                    } else if (thunderArr[i][j] > 0) {
                        drawNumber(g, i, j, thunderArr[i][j]);
                    }
                }else if(gameover&&!win&&thunderArr[i][j]==THUNDER){
                    drawThunder(g,i,j);
                }
            }
        }
        if(gameover){
            g.setFont(new Font("黑体",Font.BOLD,28));
            if(win){
                g.setColor(Color.RED);
                g.drawString("排雷成功！游戏结束",X0,Y0-15);
            }else {
                g.setColor(Color.RED);
                g.drawString("踩到雷了，游戏失败",X0,Y0-15);
            }
        }

       /* //遍历整个雷区，有雷就画雷，没雷就打印数字。
        for (int i = 0; i < LINE; i++) {
            for (int j = 0; j < LINE; j++) {
                if (thunderArr[i][j] == Thunder) {
                    drawThunder(g, i, j);
                } else if (thunderArr[i][j] > 0) {
                    drawNumber(g, i, j, thunderArr[i][j]);
                }
            }
        }*/
    }



  //画雷
  public void drawThunder(Graphics g, int row, int column) {
      int gx = X0 + column * SIZE;//格子左上角x
      int gy = Y0 + row * SIZE;//格子左上角y
      g.drawImage(image.getImage(), gx, gy, SIZE, SIZE, null);

  }
  public void drawFlag(Graphics g,int row,int column){
      int gx = X0 + column * SIZE;//格子左上角x
      int gy = Y0 + row * SIZE;//格子左上角y
      g.setColor(Color.BLACK);
      g.fillRect(gx+11,gy+8,3,20);//画黑色旗杆
      g.setColor(Color.RED);
      g.fillRect(gx+14,gy+8,12,10);//画红色旗面
    }
  //绘制周围雷的个数
  public void drawNumber(Graphics g, int row, int column, int num) {
      int gx = X0 + column * SIZE;//格子左上角x
      int gy = Y0 + row * SIZE;//格子左上角y
      g.setFont(new Font("Arial", Font.BOLD, 22));//设置字体
      g.setColor(NUMCOLORS[num - 1]);
      g.drawString(" "+num, gx + 14, gy + 28);
  }
  //按下鼠标之后
    public void handleMouse(MouseEvent e){
        if(gameover){
            return;
        }
        int x=e.getX();
        int y=e.getY();
        if(x<X0||x>=X0+LINE*SIZE){
            return;
        }
        if(y<Y0||y>=Y0+LINE*SIZE){
            return;
        }
        int row=(y-Y0)/SIZE;
        int column=(x-X0)/SIZE;
        if(e.getButton()==MouseEvent.BUTTON1){
            if(!isFlag[row][column]&&!isOpen[row][column]){
                isOpen[row][column]=true;
                openCount=openCount+1;
                if(thunderArr[row][column]==THUNDER){
                    gameover=true;
                }else if(openCount==LINE*LINE-LINE){
                    gameover=true;
                    win=true;
                }
            }
        } else if (e.getButton()==MouseEvent.BUTTON3) {
            if(!isOpen[row][column]){
                if(isFlag[row][column]){
                    isFlag[row][column]=false;
                }else {
                    isFlag[row][column]=true;
                }
            }
        }
        repaint();
    }

    //随机布雷方法setThunder
    public void setThunder() {
        int num = 0;
        //while循环控制设置雷的个数，将雷标记为-1
        while (num < LINE) {
            int x = (int) (Math.random() * LINE);
            int y = (int) (Math.random() * LINE);
            if (thunderArr[y][x] == THUNDER) {
                continue;
            }
            thunderArr[y][x] = THUNDER;//当前位置有雷
            num++;
        }
    }

    //计算8个方向雷的数目
    public void thunderNumber() {
        for (int i = 0; i < thunderArr.length; i++) {
            for (int j = 0; j < thunderArr.length; j++) {
                if (thunderArr[i][j] == THUNDER) {
                    markThunder(j,i);
                }
            }
        }
    }

    public void markThunder(int x,int y){
        //dy表示行偏移，-1表示往左偏移，1表示往右偏移
        for(int dy=-1;dy<=1;dy++){
            //dx表示列偏移，-1表示往上偏移，1表示往下偏移
            for(int dx=-1;dx<=1;dx++){
                //计算相邻格子的行号
                int ny=y+dy;
                //计算相邻格子的列号
                int nx=x+dx;
                //若超出边界，则跳过这个格子
                if(ny<0||nx<0||ny>=LINE||nx>=LINE) continue;
                //如果周围是雷，也跳过这个格子
                if(thunderArr[ny][nx]==THUNDER)continue;
                //相邻的如果是普通格子，雷数+1
                thunderArr[ny][nx]++;
            }
        }

        /*if (x+1<thunderArr.length) thunderArr[y][x+1]+=1;
        if(x-1>=0) thunderArr[y][x-1]+=1;
        if(y+1<thunderArr.length) thunderArr[y+1][x]+=1;
        if(y-1>=0)thunderArr[y-1][x]+=1;
        if(y+1<thunderArr.length&&x+1<thunderArr.length)thunderArr[y+1][x+1]+=1;
        if (y - 1 >= 0 && x - 1 >= 0) thunderArr[y - 1][x - 1] += 1;
        if (y - 1 >= 0 && x + 1 < thunderArr.length) thunderArr[y - 1][x + 1] +=
                1;
        if (y + 1 < thunderArr.length && x - 1 >= 0) thunderArr[y + 1][x - 1] +=
                1;
*/
    }


    //控制台打印
    public void print() {
        for (int i = 0; i < thunderArr.length; i++) {
            for (int j = 0; j < thunderArr.length; j++) {
                System.out.print( thunderArr[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        //创建类的对象
        MineSweeper2 ms = new MineSweeper2();
        ms.initUI();
    }
}
