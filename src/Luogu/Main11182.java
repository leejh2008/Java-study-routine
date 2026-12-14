package Luogu;

import java.util.Scanner;
// 1:无需package
// 2: 类名必须Main, 不可修改

/**
 * @author jinhong
 * @date 2026/11/18 21:45
 * @description 蓝桥——冰雹数
 */

public class Main11182 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        //输入n
        int n = scan.nextInt();
        //定义数组，用来存储数字i在冰雹变换过程中所能达到的最大值
        //变换过程中可能会超过int的范围，所以要使用long
        long[] mx = new long[n + 1];
        //初始化mx[1]为1，因为1在冰雹变换过程中不会变化
        mx[1] = 1;
        //ans记录所有mx[i]中的最大值，即最终答案
        long ans = 1;
        //依次计算从2到n之间每个数的mx[i]
        for (int i = 2; i <= n; i++) {
            //x代表当前走到的数字，初始为i
            //curr代表从i出发，到目前为止所经过的最大值，初始值为i自己
            long x = i, curr = i;
            //当x大于等于i时，就继续变换
            //一旦x<i了，说明走到了一个更小的数，它后面的mx已经算好了，无需往下变换
            while (x >= i) {
                //如果变换得到的是奇数，完成x*3+1的变换后得到新x值
                if (x % 2 == 1) x = x * 3 + 1;
                    //如果变换得到的是偶数，完成x/2的变换后得到新x值
                else x = x / 2;
                //利用Math.max函数，更新路径上的最大值
                curr = Math.max(curr, x);
            }
            //将当前路径上的最大值与后面已经算好的最大值比较取最大
            mx[i] = Math.max(curr, mx[(int) x]);
            //将刚刚算出的mx[i]和现有的最大值ans进行比较取最大，更新最大值
            ans = Math.max(ans, mx[i]);

        }
        //打印最大值结果
        System.out.println(ans);
        scan.close();
    }
}