package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/11/22 14:06
 * @description 数组与结构体-洛谷-P1614-爱与愁的心痛
 *求连续 m 个刺痛值之和的最小值
 *思路：滑动窗口，窗口每右移一格，加上新进入的数、减去离开的数
 */
public class Main11221 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //读入n（数据总数）和m（窗口长度）
        int n=sc.nextInt();
        int m= sc.nextInt();
        //读入每件事的刺痛值
        int []arr=new int [n];
        for(int i=0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        //如果窗口长度为0，输出0
        if(m==0){
            System.out.println(0);
            return;
        }
        //计算第一个窗口的刺痛值之和，作为滑动的起点
        int sum=0;
        for(int i=0;i<m;i++){
            sum+=arr[i];
        }
        //第一个窗口的和先当作最小值
        int ans=sum;
        //加上新进入的arr[i],减去离开时的arr[i-m]
        for(int i=m;i<n;i++){
            sum+=arr[i]-arr[i-m];
            //更新当前窗口和的最小值
            ans=Math.min(ans,sum);
        }
        //输出最小窗口和
        System.out.println(ans);
    }
}
