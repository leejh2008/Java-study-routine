package linklist2;
import java.util.Objects;
//双向链表（泛型化）
public class Linklist2 <T>{
    public DNode<T> head;
    public DNode<T> tail;
    public int size;
    //添加结点
    public void add(T data) {
        //创建结点对象保存数据 类名 对象名 = new 构造方法;
        DNode<T> node = new DNode<>(data);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            //把node结点保存到链表尾部
            tail.next = node;
            node.prev=tail;

            //尾结点后移
            tail=node;
        }
        size++;
    }
    public void addFirst(T data){
        DNode<T> node = new DNode<>(data);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            //原来的头结点往后移动一位
            node.next = head;
            head.prev=node;
            //新来的node变成头结点
            head=node;
        }
        size++;
    }
    //在指定位置添加结点
    public void insert(int index,T data){
        if(index<0||index>size){
            System.out.println("索引越界，插入失败！");
            return;
        }
        if(index==0){
            addFirst(data);
        } else if (index==size) {
            add(data);
        }else{
            DNode<T> next=getNode(index);
            DNode<T> prev=next.prev;
            DNode<T> node=new DNode<>(data);
            node.prev=prev;
            node.next=next;
            prev.next=node;
            next.prev=node;
            size++;
        }
    }
    //删除头结点
    public T removeFirst(){
        if(head==null){
            System.out.println("链表为空，删除失败！");
            return null;
        }
        T data=head.data;
        head=head.next;
        if(head==null){
            tail=null;
        }else {
            head.prev=null;
        }
        size--;
        return data;
    }
    //删除指定下标的结点
    public T remove(int index){
        if(index<0||index>=size){
            System.out.println("索引越界，删除失败！");
            return null;
        }
        if(index==0){
            return removeFirst();
        }
        DNode<T> target=getNode(index);
        //如果删除的是尾结点，尾结点前移，否则再add就会断链
        if(target==tail){
            tail=target.prev;
            tail.next=null;
        }else{
            //删中间结点，让前后两个结点直接相连
            target.prev.next=target.next;
            target.next.prev=target.prev;
        }
        size--;
        return target.data;
    }
    //删除第一个值为data的结点
    public boolean removes(T data) {
        int index = indexOf(data);
        if (index == -1) {
            return false;
        }
        remove(index);
        return true;
    }
    //删除指定数据的所有结点
    public int removeAll(T data){
        int count=0;
        while (removes(data)){
            count++;
        }
        return count;
    }
    //修改指定下标结点的数据

    public boolean change(int index,T data){
        if(index<0||index>=size){
            System.out.println("索引越界，修改失败！");
            return false;
        }
        DNode<T> curr=getNode(index);
        curr.data=data;
        return true;
    }

    public int size(){
        return size;
    }
    //查找第一个值为data的下标，找不到则返回-1
    // 获取头结点的数据（不删除），供其他包的栈和队列使用
    public T getFirst(){
        if(head==null){
            System.out.println("链表为空，没有头结点！");
            return null;
        }
        return head.data;
    }
    public int indexOf(T data){
        DNode<T> curr=head;
        int i=0;
        while (curr!=null){
            if(Objects.equals(curr.data, data)){
                return i;
            }
            curr=curr.next;
            i++;
        }
        return -1;
    }
    //根据下标获取结点
    //以中点为界，前半部分从头开始遍历，后半部分从尾开始遍历，优化getNode方法
    //优化getNode方法
    //如果index<=size/2,从头开始遍历，否则从尾开始遍历
    private DNode<T> getNode(int index){
        DNode<T> curr;
        if(index<size/2){
            curr=head;
            for(int i=0;i<index;i++){
                curr=curr.next;
            }
        }else{
            curr=tail;
            for(int i=size-1;i>index;i--){
                curr=curr.prev;
            }
        }
        return curr;
    }
    //正向打印链表
    public void print(){
        DNode<T> curr=head;
        while (curr!=null){
            System.out.print(curr.data+" ");
            if(curr.next!=null){
                System.out.print("<->");
            }
            curr=curr.next;
        }
        System.out.print("(size="+size+")"+ "\n");
    }
    //反向打印链表
    public void ReversePrint(){
        DNode<T> curr=tail;
        while(curr!=null){
            System.out.print(curr.data+" ");
            if(curr.prev!=null){
                System.out.print("<->");
            }
            curr=curr.prev;
        }
        System.out.print("(size="+size+")"+ "\n");
    }
    //主方法

        public static void main (String[]args){
        Linklist2<Integer> list = new Linklist2<>();
        list.add(1);
        list.add(2);
        list.add(2);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
            System.out.println("尾插： ");
            list.print();
            list.ReversePrint();
            list.addFirst(0);
            System.out.println("头插： ");
            list.print();
            list.ReversePrint();
            list.insert(1,10);
            System.out.println("插入： ");
            list.print();
            list.ReversePrint();
            list.remove(2);
            list.removes(4);
            System.out.println("删除： ");
            list.print();
            list.ReversePrint();
            list.change(3,20);
            System.out.println("修改： ");
            list.print();
            list.ReversePrint();
            list.removeAll(2);
            System.out.println("删除所有值为2的结点： ");
            list.print();
            list.ReversePrint();
            System.out.println("数据3的下标： "+list.indexOf(3));
        }
    }
    //Node封装类
    class DNode<T>{

        public T data;
        public DNode <T>next;
        public DNode <T>prev;
        //构造方法
        //如果没有写构造方法，默认会自动生成一个无参构造方法
        public DNode(T data){
            this.data=data;
        }
    }

