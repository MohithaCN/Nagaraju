interface parent1{
    void demo1(String name);
}
interface child2 extends parent1{
    void demo2(int age);
}
class grandparent implements child2{
    public void demo1(String name){
        System.out.println(name);
    }
    public void demo2(int age){
        System.out.println(age);
    }
}
public class interface3 {
    static void main(String[] args) {
        grandparent obj=new grandparent();
        obj.demo1("Niki");
        obj.demo2(25);
    }
}
