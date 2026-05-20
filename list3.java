import java.util.List;
import java.util.Vector;

public class list3 {
    static void main(String[] args) {
        List<String> m=new Vector<>();
        m.add("Hii");
        System.out.println(m);
        m.add(1,"Liki");
        System.out.println(m);
        m.add("WRY?");
        System.out.println(m);
        System.out.println(m.getLast());
        System.out.println(m.getFirst());
        m.clear();
       System.out.println(m);
       System.out.println(m.isEmpty());

    }
}
