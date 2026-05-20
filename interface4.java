interface parent2{
    void demo1(String name);
}
interface parent3{
    void demo2(int age);
}
class child3 implements parent2,parent3{
    public void demo1(String name){
        System.out.println(name);
    }
    public void demo2(int age){
        System.out.println(age);
    }
}

public class interface4 {
    static void main(String[] args) {
        child3 obj = new child3();
        obj.demo1("varshi");
        obj.demo2(20);
    }
}
