package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/11/21 15:44
 * @description
 *
 * 洛谷排序
 */
public class Main11211 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m= sc.nextInt();
        int []arr=new int[m];
        for(int i=0;i<m;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<m-1;i++){
            for(int j=0;j<m-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for(int i=0;i<m;i++){
            if(i>0) System.out.print(' ');
            System.out.print(arr[i]);
        }
        System.out.println();

    }
}
