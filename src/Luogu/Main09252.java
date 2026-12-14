package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/9/25 22:26
 * @description Bovine Bones G
 */
public class Main09252 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int[]number=new int[81];
        for (int i=1;i<=a;i++){
            for (int j=1;j<=b;j++){
                for (int k=1;k<=c;k++){
                   // number[a+b+c]=number[a+b+c]+1;
                    number[i+j+k]++;
                }
            }
        }
        int maxPlus=3;
        int maxCount=0;
        for (int sum=3;sum<=80;sum++){
            if(number[sum]>maxCount){
                maxCount=number[sum];
                maxPlus=sum;
            }
        }
        System.out.println(maxPlus);
        sc.close();
    }
}
