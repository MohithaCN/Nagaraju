import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class list1 {
    static void main(String[] args) {
        List<Integer> l=new LinkedList<>();
        l.add(10);
        System.out.println(l);
        l.add(50);
        System.out.println(l);
        l.add(30);
        System.out.println(l);
        l.add(90);
        System.out.println(l);
        l.add(1,70);
        System.out.println(l);
        l.get(1);
        System.out.println(l);
        l.addLast(100);
        System.out.println(l);
       /*l.clear();
       System.out.println(l);
       l.isEmpty();
       System.out.println(l);*/
        l.removeFirst();
        System.out.println(l);

    }
}
