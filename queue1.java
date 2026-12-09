import java.util.*;
class queue1{
    public static void main(String[] args){
        Queue<Integer> st=new LinkedList<>();
        st.add(10);     //it will add the element in queue
        st.offer(20);
        st.add(30);
        st.remove();  //it will remove the first element

        st.poll();    //it will also remove the first element
        System.out.println(st);

    }
}