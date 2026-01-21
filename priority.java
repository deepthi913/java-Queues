import java.util.*;

public class priority
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        Queue<Integer> pq=new PriorityQueue<>();
        for(int i=1;i<=5;i++)
        {
         int n=sc.nextInt();
         pq.add(n);
        }
        pq.poll(); // it removes the first element
        System.out.println(pq.contains(5));
        System.out.println(pq);//the lowest number comes first place
        for(int i:pq)
        {
            System.out.println(i);// it doesn't give order wise excepty first element

        }
        // while(!pq.isEmpty())
        // {
        //     System.out.println(pq.poll());//using while or for loop the elements are come ascending order
        // }



         //addition:-offer,add
         // retrival:-peek()
         //Remove:-poll,remove
         //contains()  
         //size()


    }
}