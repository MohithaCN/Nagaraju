import java.util.List;
import java.util.Stack;
public class List4 {
    static void main(String[] args) {
        Stack<Float> n=new Stack<>();
        System.out.println(n.add(10.0f));
        n.add(5.5f);
        System.out.println(n);
        n.pop();
        System.out.println(n);
        n.push(12.4f);
        System.out.println(n);
        n.add(9.8f);
        System.out.println(n);
        n.add(1,7.4f);
        System.out.println(n);
        n.peek();
        System.out.println(n);
        System.out.println(n.get(1));
        n.addLast(10f);
        System.out.println(n);
       /*l.clear();
       System.out.println(l);
       l.isEmpty();
       System.out.println(l);*/
        n.removeFirst();
        System.out.println(n);
        System.out.println(n.equals(10.0f));

    }
}