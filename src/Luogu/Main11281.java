package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/11/28 13:54
 * @description
 * 整数反转
 */
public class Main11281 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextInt();
        long reverse=0;
        while(n!=0){
            reverse=reverse*10+n%10;
            n=n/10;
        }
        System.out.println(reverse);
    }
}
