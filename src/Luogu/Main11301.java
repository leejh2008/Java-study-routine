package Luogu;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/11/30 19:36
 * @description
 * P3156 【深基15.例1】询问学号
 * @link https://www.luogu.com.cn/problem/P3156
 */
public class Main11301 {
    //旧版：算法正确，但超时超内存
    /*public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int m= sc.nextInt();
        int []arr=new int[n+1];
        for(int i=1;i<=n;i++){
            arr[i]=sc.nextInt();
        }
        for(int j=1;j<=m;j++){
            int i=sc.nextInt();
            System.out.println(arr[i]);
        }
    }*/
    //新版
    public static void main(String[] args) throws IOException {
        // StreamTokenizer = Stream（流）+ Token（记号）+ izer（……器），分词器
        // st = stream tokenizer 的缩写
        // BufferedReader = Buffered（带缓冲的）+ Reader（读取器），带"小货架"的字符读取器
        // InputStreamReader = InputStream（输入字节流）+ Reader，把字节流转换成字符流
        // System.in 是最原始的字节流 → InputStreamReader 转成字符
        //                          → BufferedReader 加缓冲 → StreamTokenizer 切成数字
        StreamTokenizer st=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        // 第一步 nextToken()：next（下一个）+ token（记号）→ 读下一个词，只"读"不"给"
        st.nextToken();
        // 第二步 st.nval：nval = number value（数字值），上一步读到的数存在这里
        // nval 是 double 类型，所以要 (int) 强制转换成 int
        // (int) 叫"强制类型转换"（cast），把 double 的 10.0 变成 int 的 10
        int n=(int)st.nval;
        st.nextToken();
        int m=(int)st.nval;
        int[]arr=new int[n+1];
        for(int i=1;i<=n;i++){
            st.nextToken();
            arr[i]=(int)st.nval;
        }

        // 【差异 5】输出方式不同：先攒起来，最后一次输出
        // StringBuilder = String（字符串）+ Builder（构建器），专门高效拼接字符串
        // sb = string builder 的缩写
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<m;i++){
            st.nextToken();
            int k=(int)st.nval;

            // append = 追加（附加在末尾）；先追加答案，再追加换行符
            // '\n' = 换行字符（n = newline）。单引号表示单个字符
            // append 返回自己，所以能连着写（链式调用）
            sb.append(arr[k]).append("\n");
        }
        System.out.print(sb);
    }
}
