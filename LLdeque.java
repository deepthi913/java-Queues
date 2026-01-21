import java.util.*;
public class LLdeque
{
    public static void main(String[] args)
    {
        Deque<Integer> ad=new LinkedList<>();
        ad.add("deepthi");
        ad.addFirst("siva");
        ad.addLast("jyothi");
        ad.add("srinu"); // it  adds last
        System.out.println(ad);
        System.out.println(ad.size());
        System.out.println(ad.poll());//it removes first element
        System.out.println(ad);
        System.out.println(ad.pollFirst());
        System.out.println(ad);
        System.out.println(ad.pollLast());
         //addition:-offer,add,offerFirst,offerLast,addFirst,addLast
         // retrival:-peek() peekFirst() peekLast()
         //Remove:-poll,remove,pollLast,pollFirst,removeFirst,removeLast
         //size();
    }
}