package Stack;
import linklist2.Linklist2;
/**
 * @author jinhong
 * @date 2026/12/11 15:34
 * @description
 */
public class LinkStack <T>{
    private Linklist2<T>list=new Linklist2<>();
    //入栈
    public void push(T data){
        list.addFirst(data);
    }
    //出栈
    public T pop(){
        return list.removeFirst();
    }
    //查看栈顶元素
    public T peek(){
        return list.getFirst();
    }
    //判断栈是否为空
    public boolean isEmpty(){
        return list.size()==0;
    }
    //栈中元素的个数
    public int size(){
        return list.size();
    }
    //打印栈中元素
    public void print(){
        System.out.println("栈顶->栈底： ");
        list.print();
    }

    public static void main(String[] args) {
        LinkStack<Integer>s=new LinkStack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);
        s.print();
        System.out.println("栈顶元素为： "+s.peek());
        s.pop();
        s.pop();
        s.pop();
        s.pop();
        s.pop();
        System.out.println("栈是否为空 "+s.isEmpty());

        s.print();
    }
}
