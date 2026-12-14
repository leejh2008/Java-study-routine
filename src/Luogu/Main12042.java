package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/12/4 18:38
 * @description P5744培训
 */
public class Main12042 {
    static class Student {
        String name;
        int Age;
        int Score;
    }

    static Student train(Student s) {
        Student t = new Student();
        t.name = s.name;
        t.Age = s.Age + 1;
        t.Score = Math.min(s.Score * 6 / 5, 600);
        return t;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        for(int i=0;i<n;i++){
            Student s=new Student();
            s.name=sc.next();
            s.Age=sc.nextInt();
            s.Score=sc.nextInt();
            Student t=train(s);
            System.out.println(t.name+" "+t.Age+" "+t.Score);
        }
    }
}