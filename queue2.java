import java.util.ArrayDeque;

public class queue2 {
    static void main(String[] args) {
        ArrayDeque<Integer> a=new ArrayDeque<>();
        a.push(12);
        System.out.println(a);
        a.offer(20);
        System.out.println(a);
        a.add(6);
        System.out.println(a);
        a.offerFirst(13);
        System.out.println(a);
        a.offerLast(90);
        System.out.println(a);
        a.pop();
        System.out.println(a);
        a.poll();
        System.out.println(a);
        System.out.println(a.peek());
        System.out.println(a.size());
        System.out.println(a.isEmpty());
    }
}
//not follow acessending order