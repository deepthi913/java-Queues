import java.util.*;

class LLqueue {
    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.add(10);    // enqueue
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);

        System.out.println(q);
        System.out.println(q.poll());
        System.out.println(q.peek());
        System.out.println(q.contains(5));
        System.out.println(!q.isEmpty());
        Object[] obj = q.toArray();
        for(int i:q)
        {
            System.out.println(i);
        }
        

    }
}
