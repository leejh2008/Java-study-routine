package HashMap;

import java.util.*;


/**
 * @author jinhong
 * @date 2026/12/6 11:19
 * @description 哈希表
 */
public class Hashmap1206 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String line=sc.nextLine();
        HashMap <Character,Integer> hm=new HashMap<>();
        for(int i=0;i<line.length();i++){
            char c=line.charAt(i);
            if(hm.containsKey(c)){
                Integer val=hm.get(c);
                hm.put(c,val+1);
            }else{
                hm.put(c,1);
            }
        }
        Set<Map.Entry<Character,Integer>> mpSet= hm.entrySet();
        Iterator<Map.Entry<Character,Integer>> iterator=mpSet.iterator();
        while(iterator.hasNext()){
            Map.Entry<Character,Integer> entry=iterator.next();
            System.out.println(entry.getKey()+": "+entry.getValue());
        }

    }
}
