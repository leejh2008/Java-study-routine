package HashMap;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/12/11 19:19
 * @description 哈希表的应用-超市收银结账
 */
public class SupermatketCashier {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        HashMap<String,Double>priceMap=new HashMap<>();
        priceMap.put("apple",1.5);
        priceMap.put("banana",2.0);
        priceMap.put("pineapple",2.5);
        priceMap.put("agg",0.8);
        System.out.println("请输入商品名称（用空格隔开）： ");
        String line= sc.nextLine();
        String []items=line.split(" ");
        HashMap<String,Integer>cart=new HashMap<>();
        //增强for循环：对于items数组里的每一个String类型的元素，依次把他叫做item，然后执行大括号里的代码
        for(String item:items){
            cart.put(item,cart.getOrDefault(item,0)+1);
        }
        double total=0;
        System.out.println("----购物小票----");
        for(Map.Entry<String,Integer>enrty:cart.entrySet()){
            String name= enrty.getKey();
            int count= enrty.getValue();
            if(priceMap.containsKey(name)){
                double price=priceMap.get(name);
                double subTotal=price*count;
                total+=subTotal;
                System.out.println(name+" x"+count+" 单价:"+price+" 小计："+subTotal);
            }else {
                System.out.println(name+" 不在商品库中，无法结算！");
            }
        }
        System.out.println("合计："+total+" 元");
    }
}
