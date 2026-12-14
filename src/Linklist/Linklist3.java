package Linklist;

/**
 * @author jinhong
 * @date 2026/12/7 18:23
 * @description
 * 根据文档步骤实现链表
 */
public class Linklist3 {
   static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
        }
    }
     static class Linklist{
        private Node head;
        private Node tail;
        private int size;
        public void add(int data){
            Node node=new Node(data);
            if(head==null){
                head=node;
                tail=node;
            }else{
                tail.next=node;
                tail=node;
            }
            size++;
        }
        public void add(int index,int data){
            if(index<0||index>size){
                System.out.println("索引越界，添加失败！");
                return;
            }
            Node node=new Node(data);
            if(index==0){
                node.next=head;
                head=node;
                if(size==0){
                    tail=node;
                }
            }else{
                Node curr=head;
                for(int i=0;i<index-1;i++){
                    curr=curr.next;
                }
                node.next=curr.next;
                curr.next=node;
                if(index==size){
                    tail=node;
                }
            }
            size++;
        }

        public int remove(int index) {
            if (index < 0 || index > size) {
                System.out.println("索引越界，添加失败！");
                return -1;
            }
            Node removed;
            if(index==0){
                removed=head;
                head=head.next;
                if(head==null){
                    tail=null;
                }
            }else {
                Node curr=head;
                for (int i=0;i<index-1;i++){
                    curr=curr.next;
                }
                removed=curr.next;
                curr.next=removed.next;
                if(removed==tail){
                    tail=curr;
                }
            }
            size--;
            return removed.data;
        }
        public boolean removes(int data){
            Node curr=head;
            int index=0;
            while(curr!=null){
                if(curr.data==data){
                    remove(index);
                    return true;//找到删除就直接返回，跳出循环
                }
                curr=curr.next;
                index++;
            }
            return false;
        }
        public int removeAll(int data){
            int count=0;
            Node curr=head;
            int index=0;
            while(curr!=null){
                if(curr.data==data){
                    remove(index);
                    count++;
                }else {
                    index++;//没删除下标就往后移
                }
                curr=curr.next;

            }
            return count;

        }
        public int getNode(int index){
            if(index<0||index>size){
                System.out.println("索引越界！");
                return -1;
            }
            Node curr=head;
            for(int i=0;i<index;i++){
                curr=curr.next;
            }
            return curr.data;
        }
        public int size(){
            return size;
        }
        public void reverse(){
            Node prev=null;
            Node curr=head;
            while(curr!=null){
                Node next=curr.next;
                curr.next=prev;
                prev=curr;
                curr=next;
            }
            head=prev;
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
            System.out.print("(size="+size+")"+"\n");
        }

    }
    public static void main(String[] args) {
        Linklist list=new Linklist();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(30);
        list.add(30);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(3,99);
        list.remove(5);
        list.removes(30);
        list.removeAll(30);
        list.print();
        System.out.println(list.getNode(3));
        list.reverse();
        list.print();


    }
}
