package lanqiao;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/9/17 13:53
 * @description 饮料换购
 */
public class Main09171 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=n;//记录当前喝到的饮料数
        int c=n;//记录初始瓶盖数
        while (c>=3){
          int nc=c/3;
          a+=nc;
          c=n%3+nc;
        }
        System.out.println(a);
    }
}
