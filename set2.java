import java.util.TreeSet;

public class set2 {
    static void main(String[] args) {
        TreeSet<Integer> t=new TreeSet<>();
        t.add(123);
        System.out.println(t);
        t.add(23);
        System.out.println(t);
        t.add(56);
        System.out.println(t);
        t.add(12);
        System.out.println(t);
        System.out.println(t.isEmpty());
        System.out.println(t.removeFirst());
        System.out.println(t.lower(12));
        System.out.println(t.lower(123));
        System.out.println(t.floor(123));  //same as lower
        System.out.println(t.higher(12));
        System.out.println(t.ceiling(12)); //same as higher
        System.out.println(t.size());
    }
}
