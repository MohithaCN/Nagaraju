import java.util.HashSet;

public class set1 {
    static void main(String[] args) {
        HashSet<Integer> h=new HashSet<>();
        h.add(12);
        System.out.println(h);
        h.add(30);
        System.out.println(h);
        h.add(35);
        System.out.println(h);
        System.out.println(h.isEmpty());
        h.remove(30);
        System.out.println(h);
        System.out.println(h.size());
    }
}
//Hashset.