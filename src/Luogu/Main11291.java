package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/11/29 23:44
 * @description 洛谷P1217回文质数
 * @link https://www.luogu.com.cn/problem/P1217
 * 编译通过正确，运行结果超时
 */
public class Main11291 {
    //静态方法，判断是否为回文数
    static boolean isPalindrome(int n){
        int original=n;
        int reversed=0;
        while(n>0){
            //数字的反转方法
            reversed=reversed*10+n%10;
            n/=10;
        }
        return original==reversed;
    }
    //静态方法，判断是否为质数
    static boolean isPrime(int n){
        if(n<2)return false;
        //试除法
        for(int i=2;(long)i*i<=n;i++){
            if(n%i==0)return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //输入上界和下界
        int a= sc.nextInt();
        int b= sc.nextInt();
        //遍历上界和下界之间所有的数，要同时满足是回文数且是质数
        for(int i=a;i<=b;i++){
            if(isPalindrome(i)&&isPrime(i)){
                //打印回文质数
                System.out.println(i);
            }
        }

    }


}
