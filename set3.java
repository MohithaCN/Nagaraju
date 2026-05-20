import java.util.LinkedHashSet;

public class set3 {
    static void main(String[] args) {
        LinkedHashSet<Integer> l=new LinkedHashSet<>();
        l.add(12);
        System.out.println(l);
        l.add(34);
        System.out.println(l);
        l.add(47);
        System.out.println(l);
        l.add(45);
        System.out.println(l);
        System.out.println(l.removeFirst());
        System.out.println(l);
    }
}
