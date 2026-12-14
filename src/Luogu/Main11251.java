package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/11/25 12:41
 * @description 洛谷 函数与结构体 质因数分解
 * 已知正整数 n 是两个不同的质数的乘积，试求出两者中较大的那个质数。
 */
public class Main11251 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n= sc.nextInt();
        for(long i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                System.out.println(n/i);
                return;
            }
        }
    }
}
