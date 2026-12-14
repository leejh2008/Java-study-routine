package lanqiao;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/12/10 13:49
 * @description 字符计数
 */
public class Main12101 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word=sc.nextLine();
        int yuan= 0;
        int fu= 0;
        for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
                yuan++;
            }else {
                fu++;
            }
        }
        System.out.println(yuan);
        System.out.println(fu);

    }
}
