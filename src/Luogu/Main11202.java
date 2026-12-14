package Luogu;
import java.util.Scanner;
//函数与结构体P5461赦免战俘
/**
 * @author jinhong
 * @date 2026/11/20 16:43
 * @description
 */
public class Main11202 {
    static int [][] a;
    static void solve(int x,int y,int len){
        if(len==1)return;
        int h=len/2;
        for(int i=x;i<x+h;i++){
            for(int j=y;j<y+h;j++){
                a[i][j]=0;
            }
        }
        solve(x,y+h,h);//左下角
        solve(x+h,y,h);//右上角
        solve(x+h,y+h,h);//右下角
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int size=1<<n;//二进制左移n位，相当于2的n次方(要深入了解）
        a=new int[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                a[i][j]=1;
            }
        }
        solve(0,0,size);
        // 先把所有内容拼进 StringBuilder，最后一次性输出
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (j > 0) sb.append(' ');   // 数字之间一个空格
                sb.append(a[i][j]);
            }
            sb.append('\n');                  // 每行结束换行
        }
        System.out.print(sb);                 // 整个程序只输出这一次

       /* for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(j>0) System.out.print(" ");
                System.out.print(a[i][j]);
            }
            System.out.println();
        }*/

    }
}
