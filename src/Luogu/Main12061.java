package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/12/6 21:46
 * @description
 * 数组-杨辉三角
 */
public class Main12061 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int [][]arr=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                //如果当前记录的元素在杨辉三角的边界上，值都为1
                if(j==0||j==i){
                    arr[i][j]=1;
                    //该处的值等于它肩上值的和
                }else{
                    arr[i][j]=arr[i-1][j-1]+arr[i-1][j];
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                sb.append(arr[i][j]);
                //不是本行的最后一个元素时，添加空格
                if(j<i){
                    sb.append(" ");
                }
            }
            //每行结束后添加换行
            sb.append("\n");
        }
        //输出结果
        System.out.println(sb);
    }
}
