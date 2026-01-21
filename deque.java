import java.util.*;

class deque
{
    public static void main(String args[])
    {
        ArrayDeque<String> ad=new ArrayDeque<>();// dont write queue<String> ad=new ArrayDeque<>();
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
        // Scanner sc=new Scanner(System.in);
        // ArrayDeque<Integer> dq=new ArrayDeque<>();
        // for(int i=1;i<=4;i++)
        // {
        //  int n=sc.nextInt();
        //  dq.add(n);
        // }
        // dq.addFirst(3);
        // dq.addLast(1);
        // System.out.println(dq);
        // System.out.println(dq.contains(5));
        // System.out.println(dq.peek());
        // System.out.println(dq.poll());
        // System.out.println(dq.removeFirst());
        // System.out.println(dq.removeLast());
        // System.out.println(dq);
        // for(int i:dq)
        // {
        //     System.out.println(i);
        // }
        // this is interface
        // interface Family
        // {
        //     void Mother();
        //     void Father();
        //     void ElderBrother();
        // }
        // void deepthi implemnts family{
        //     public void Mother()
        //     {
        //         System.out.println("Jyothi")
        //     }
        //     puclic void Father()
        //     {
        //         System.out.println("Srinu")
        //     }
        // }
        // public class deque{
        //     public static void main(String args[])
        //     {
        //         Family f=new deepthi();
        //         f.Mother();
        //     }
            

        // }
        


        




        




        

    }
}