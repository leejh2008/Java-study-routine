package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/12/1 16:56
 * @description
 */
public class Main12031 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long sum=0;
        int n=0;
        while (sc.hasNextInt()){
            sum+=sc.nextInt();
            n++;
        }
        System.out.println(sum*(1L<<(n-1)));
    }
}
