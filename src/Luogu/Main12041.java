package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/12/4 18:23
 * @description P5743猴子吃桃
 */
public class Main12041 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        long k=1;
        for(int i=1;i<n;i++){
            k=(k+1)*2;

        }
        System.out.println(k);
    }
}
