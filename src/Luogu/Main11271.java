package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/11/26 10:40
 * @description
 * 洛谷-函数与结构体
 * P1304 哥德巴赫猜想
 * 输入一个偶数 N，验证 4∼N 所有偶数是否符合哥德巴赫猜想：任一大于 2
 * 的偶数都可写成两个质数之和。如果一个数不止一种分法，则输出第一个加数相比其他分法最小的方案。
 * 例如 10，10=3+7=5+5，则 10=5+5 是错误答案。
 */
public class Main11271 {
    //判断质数
    static boolean isPrime(int m){
        if(m<2)return false;
        for(int i=2;i*i<=m;i++){
            if(m%i==0)return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        for(int a=4;a<=n;a+=2){
            for(int b=2;b<=a;b++){
                if(isPrime(b)&&isPrime(a-b)){
                    System.out.println(a+"="+b+"+"+(a-b));
                    break;
                }
            }
        }
    }
}
