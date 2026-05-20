import java.util.LinkedList;
import java.util.List;

public class list2 {
    static void main(String[] args) {
        List<String> s=new LinkedList<>();
        s.add("Hello");
        System.out.println(s);
        s.add(1,"Abhi");
        System.out.println(s);
        s.add("HRY?");
        System.out.println(s);
        System.out.println(s.getLast());
        System.out.println(s.getFirst());
        s.clear();
        System.out.println(s);
        System.out.println(s.isEmpty());
    }
}
