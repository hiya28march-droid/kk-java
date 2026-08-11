import java.util.*;
public class kk104 {
    public static void main(String[] args) {
        Queue<Integer> q=new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q);
        q.remove();
        System.out.println(q);
        q.offer(20);
        System.out.println(q.poll());
        System.out.println(q.peek());

        
    }
    
}
