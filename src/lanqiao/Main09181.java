package lanqiao;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/9/18 14:09
 * @description
 */

    public class Main09181 {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int k=sc.nextInt();


            int position=0;
            for (int i=2;i<=n;i++){
                position=(position+k)%i;
            }


            System.out.println(position+1);
            sc.close();
        }
    }


