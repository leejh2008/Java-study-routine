package Linklist;
//单向链表
public class Linklist1 {
    public Node head;
    public Node tail;
    public int size;
    //添加结点
    public void add(int data) {
        //创建结点对象保存数据 类名 对象名 = new 构造方法;
        Node node = new Node(data);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            //把node结点保存到链表尾部
            tail.next = node;
            //尾结点后移
            tail=node;
        }
        size++;
    }
    public void addFirst(int data){
        Node node = new Node(data);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            //原来的头结点往后移动一位
            node.next = head;
            //新来的node变成头结点
            head=node;
        }
        size++;
    }
    //在指定位置添加结点
    public void insert(int index,int data){
        if(index<0||index>size){
            System.out.println("索引越界，插入失败！");
            return;
        }
        if(index==0){
            addFirst(data);
        } else if (index==size) {
            add(data);
        }else{
            Node prev=getNode(index-1);
            Node node=new Node(data);
            node.next=prev.next;
            prev.next=node;
            size++;
        }
    }
    public int removeFirst(){
        if(head==null){
            System.out.println("链表为空，删除失败！");
            return -1;

        }
        int data=head.data;
        head=head.next;
        if(head==null){
            tail=null;
        }
        size--;
        return data;
    }
    public int remove(int index){
        if(index<0||index>=size){
            System.out.println("索引越界，删除失败！");
            return -1;
        }
        if(index==0){
            return removeFirst();
        }
        Node prev=getNode(index-1);
        Node target=prev.next;
        prev.next=target.next;
        //如果删除的是尾结点，尾结点前移，否则再add就会断链
        if(target==tail){
            tail=prev;
        }
        size--;
        return target.data;
    }
    //删除值为data的结点
    public boolean removes(int data) {
        int index = indexOf(data);
        if (index == -1) {
            return false;
        }
        remove(index);
        return true;
    }
    public int removeAll(int data){
        int count=0;
        while (removes(data)){
            count++;
        }
        return count;
    }

    public boolean change(int index,int data){
        if(index<0||index>=size){
            System.out.println("索引越界，修改失败！");
            return false;
        }
        Node curr=getNode(index);
        curr.data=data;
        return true;
    }

    public int size(){
        return size;
    }
    //查找第一个值为data的下标，找不到则返回-1
    public int indexOf(int data){
        Node curr=head;
        int i=0;//head初始下标为0
        while (curr!=null){
            //如果找到，则返回下标
            if(curr.data==data){
                return i;
            }
            //  curr后移
            curr=curr.next;
            //下标后移
            i++;
        }
        return -1;
    }
    //根据下标获取结点
    private Node getNode(int index){
        if(index<0||index>=size){
            System.out.println("index越界！");
            return null;
        }
        Node curr=head;
        for(int i=0;i<index;i++){
            //curr后移
            curr=curr.next;
        }
        //如果找到，则返回结点
        return curr;
    }
    //根据快慢指针来验证是否存在环状链表
    public boolean isLoop(){
        Node fast=head;
        Node slow=head;
        while (fast.next!=null&&slow.next!=null){
            fast=fast.next.next;
            slow=fast.next;
            if(fast==slow){
                return true;
            }
        }
        return false;
    }
    //合并两个有序链表
    public Node merge(Node head1,Node head2){
        Node curr1=head1;
        Node curr2=head2;
        Node nHead=new Node(-1);
        Node nTail=nHead;
        while (curr1!=null&&curr2!=null){
            if(curr1.data<curr2.data){
                nTail.next=curr1;
                curr1=curr1.next;
            }else{
                nTail.next=curr2;
                curr2=curr2.next;
            }
            nTail=nTail.next;
        }
        if(curr1!=null){
            nTail.next=curr1;
        }
        if(curr2!=null){
            nTail.next=curr2;
        }
        return nHead.next;
    }
    public void print(){
        Node curr=head;
        while (curr!=null){
            System.out.print(curr.data+" ");
            if(curr.next!=null){
                System.out.print("->");
            }
            curr=curr.next;
        }
        System.out.print("(size="+size+")"+ "\n");
    }
    //主方法

        public static void main (String[]args){
        Linklist1 list = new Linklist1();
        list.add(1);
        list.add(2);
        list.add(2);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
            System.out.println("尾插： ");
            list.print();
            list.addFirst(0);
            System.out.println("头插： ");
            list.print();
            list.insert(1,10);
            System.out.println("插入： ");
            list.print();
            list.remove(2);
            list.removes(4);
            System.out.println("删除： ");
            list.print();
            list.change(3,20);
            System.out.println("修改： ");
            list.removeAll(2);
            System.out.println("删除所有值为2的结点： ");
            list.print();
            System.out.println("数据3的下标： "+list.indexOf(3));
        }
    }
    //Node封装类
    class Node{

        public int data;
        public Node next;
        //构造方法
        //如果没有写构造方法，默认会自动生成一个无参构造方法
        public Node(int data){
            this.data=data;
        }
    }

