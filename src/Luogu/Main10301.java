package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/10/30 16:37
 * @description 歌唱比赛
 */
public class Main10301 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //n个歌手m个评委
        int n= sc.nextInt();
        int m= sc.nextInt();
        //记录所有同学中，去掉最高分和最低分总和后的最大值，初始值-1
        int maxSum=-1;
        //外层循环：遍历每个歌手
        for (int i=0;i<n;i++){
            //每个歌手的总分
            int sum=0;
            //每个歌手的最高分
            int max=0;
            //每个歌手的最低分
            int min=0;
            //内层循环：遍历每个评委的评分
            for(int j=0;j<m;j++) {
                //当前评委的评分
                int x = sc.nextInt();
                //如果当前评委是第一个评委
                if (j == 0) {
                    //当前评委的评分既是最高分也是最低分
                    max = x;
                    min = x;
                } else {
                    //如果当前评委的评分高于最高分，则更新最高分
                    if (x > max) {
                        max = x;
                    }
                    //如果当前评委的评分低于最低分，则更新最低分
                    if (x < min) {
                        min = x;
                    }

                }
                //将当前评委的评分加到总分中
                sum += x;
            }
            //curr表示该歌手去掉一个最高分和一个最低分后的总分
            int curr=sum-max-min;
            //如果当前歌手去极值后的总分大于maxSum，则更新maxSum
            if(curr>maxSum) maxSum=curr;
        }
        //输出去掉最高分和最低分后的平均分，保留两位小数
        System.out.printf("%.2f%n",(double)maxSum/(m-2));
    }
}

