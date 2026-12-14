package Luogu;

import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/11/23 23:43
 * @description 洛谷 函数与结构体 P5742评等级
 * 题目描述
 * 现有 N 名同学，每名同学需要设计一个结构体记录以下信息：学号、学业成绩和素质拓展成绩、综合分数（实数）。每行读入同学的学号、学业成绩和素质拓展成绩，并且计算综合分数（分别按照 70% 和 30% 权重累加）
 * ，存入结构体中。还需要在结构体中定义一个成员函数，返回该结构体对象的学业成绩和素质拓展成绩的总分。
 * 然后需要设计一个函数，其参数是一个学生结构体对象，判断该学生是否“优秀”。优秀的定义是学业和素质拓展成绩总分大于 140 分，且综合分数不小于 80 分。
 * 当然通过本题很容易啦，本题只是为了帮助你训练结构体的使用方法。
 * 本题存在精度误差问题，请将 a * 0.7 + b * 0.3 与 80 比较 转化为 a * 7 + b * 3 与 800 比较。
 * 输入格式
 * 第一行一个整数 N。
 * 接下来 N 行，每行 3 个整数，依次代表学号、学业成绩和素质拓展成绩。
 * 输出格式
 * N 行，如果第 i 名学生是优秀的，输出 Excellent，否则输出 Not excellent
 */

class Student {
    int id;
    int a;
    int b;
    double score;

    Student(int id, int a, int b) {
        this.id = id;
        this.a = a;
        this.b = b;
        this.score = a * 0.7 + b * 0.3;
    }

    int total() {
        return a + b;
    }
}

public class Main11241 {
    static boolean isExcellent(Student s) {
        return s.total() > 140 && s.a * 7 + s.b * 3 >= 800;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {

            int id = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();

            Student s = new Student(id, a, b);
            if (isExcellent(s)) {
                System.out.println("Excellent");
            } else {
                System.out.println("Not excellent");
            }
        }
    }

}