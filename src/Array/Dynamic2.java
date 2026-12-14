package Array;

/**
 * @author jinhong
 * @date 2026/11/21 21:44
 * @description 动态数组第二版
 */
public class Dynamic2<E> {
    private Object []arr;
    private static int len=10;
    private int size=0;
    //有参构造方法
    public Dynamic2(int len){
        arr=new Object [len];
    }
    //无参构造方法
    public Dynamic2(){
        arr=new Object [len];
    }
    //扩容方法
    public void expand(){
        Object []nArr=new Object [arr.length*2];
        for(int i=0;i<arr.length;i++){
            nArr[i]=arr[i];
        }
        arr=nArr;
    }
    public void add(E data){
        if(size==arr.length){
            expand();
        }
        arr[size]=data;
        size++;
    }
    public E insert(int index,E data){
        if(index<0||index>size){
            System.out.println("index越界");
            return null;
        }
        if(size==arr.length){
            expand();
        }
      for(int i=size;i>index;i--){
          arr[i]=arr[i-1];
      }
        arr[index]=data;
        size++;
        return data;
    }
    public E  remove(int index){
        if(index<0||index>=arr.length){
            System.out.println("index越界");
            return null;
        }
        E re=(E)arr[index];
        for(int i=index;i<size-1;i++){
            arr[i]=arr[i+1];
        }
        size--;
        return re;
    }
    public boolean removes(E data){
        for(int i=0;i<size;i++){
            if(arr[i].equals(data)){
                remove(i);
                return true;
            }
        }
        return false;
    }
    public boolean removeAll(E data){
        boolean flag=false;
        for(int i=0;i<size;i++){
            if(arr[i].equals(data)){
                remove(i);
                i--;
                flag=true;
            }

        }
        return flag;
    }
    public E get(int index){
        if(index<0||index>=arr.length){
            System.out.println("index越界");
            return null;
        }
        return (E)arr[index];
    }
    public int size(){
        return size;
    }

    public static void main(String[] args) {
        Dynamic2 <Integer> list=new Dynamic2<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(30);
        list.add(30);
        list.add(30);
        list.insert(2,50);

        list.add(40);
        //list.removes(40);
       System.out.println("remove:"+list.removeAll(30));
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i)+" ");
        }
        Dynamic2<String>list2=new Dynamic2<>();
        list2.add("hello");
        list2.add("world");
        System.out.println(list2.get(0));
    }
}
