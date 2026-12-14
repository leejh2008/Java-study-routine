package Luogu;
//分支结构P5713洛谷团队系统
import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/11/20 09:51
 * @description
 */
public class Main11201 {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int t1 = 5 * n;
        int t2 = 3 * n + 11;
        if (t1 < t2)
            System.out.println("Local");
        else
            System.out.println("Luogu");
    }
}
