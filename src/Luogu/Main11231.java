package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/11/23 16:57
 * @description 洛谷P1161开灯
 * 题目大意（P1161 开灯）
 * 有无限多盏灯，编号 1, 2, 3, …，一开始全部是关的。按一下开关，灯的状态翻转（开变关，关变开）。
 * 进行 n 次操作，每次给出一个实数 a 和一个正整数 t，把编号为 ⌊a⌋, ⌊2a⌋, ⌊3a⌋, …, ⌊ta⌋ 的灯各按一次（⌊x⌋ 表示 x 的整数部分）。
 * n 次操作后，有且只有一盏灯是开的，求这盏灯的编号。
 * 输入：
 * 第一行：正整数 n
 * 接下来 n 行，每行两个数 aᵢ 和 tᵢ（aᵢ 是小数点后恰好 6 位的实数，tᵢ 是正整数）
 输出： 那盏开着的灯的编号。
 * 数据范围： n ≤ 5000，1 ≤ aᵢ < 1000，所有 tᵢ 之和 T ≤ 2000000，且 tᵢ × aᵢ 的最大值不超过 2000000。
 */
public class Main11231 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        //创建light数组，用于记录每盏灯的状态
        //light数组初始化为0，表示所有灯都关着
        int []light=new int [2000001]; //light数组初始化为0，表示所有灯都关着
        //循环遍历n次输入
        for(int i=0;i<n;i++){
            double a= sc.nextDouble();
            long t=sc.nextLong();
            // 把 a 变成整数 A = a * 10^6，避免 double 的误差
            long A=Math.round(a*1000000);
            for(long k=1;k<=t;k++){
                //灯号floor(k*a)
                int num=(int)(k*A/1000000);
                //按一下，灯的状态翻转
                light[num]=1-light[num];
            }
        }
        //找出开着的那盏灯
        for(int i=0;i<2000000;i++){
            if(light[i]==1){
                System.out.println(i);
                break;
            }
        }
    }
}
