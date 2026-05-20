import java.util.PriorityQueue;

public class queue1 {       //it is a interface (queue)
    static void main(String[] args) {
        PriorityQueue<Integer> p=new PriorityQueue<>();
        p.offer(10);

        System.out.println(p);
        p.offer(20);
        System.out.println(p);
        p.offer(30);
        System.out.println(p);
        p.poll();
        System.out.println(p);
        System.out.println(p.peek());
        System.out.println(p.size());
        System.out.println(p.contains(30));
        System.out.println(p.spliterator());
        System.out.println(p.toArray());
        System.out.println(p.comparator());
        System.out.println(p.hashCode());
    }
}
