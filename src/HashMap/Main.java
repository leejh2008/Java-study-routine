package HashMap;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/9/23 09:05
 * @description
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        HashMap<Character, Integer> hm = new HashMap<>();
        //取出字符中单个字母
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            //判断当前哈希表中是否存在c字符
            //如果存在，频率+1
            if (hm.containsKey(c)) {
                Integer val = hm.get(c);
                hm.put(c, val + 1);
            } else {//不存在
                //把当前字母存入map中
                hm.put(c,1);
            }


        }
        //输出每个字符所对应的次数
        //entry对象：所有的k-v键值对
        //hm.entrySet()获取哈希表中所有映射数据的Set集合
        //HashMap 本身不能直接 for 循环，entrySet() 就是把它"打包"成一个可以遍历的集合。
        for (Map.Entry<Character,Integer>entry: hm.entrySet()){
            //entry.getKey():从当前这一对里取出key
            System.out.println(entry.getKey()+"："+entry.getValue());
        }
    }
}
