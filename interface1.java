interface A1{
    void demo();
    void java();   //they are the abstract method no need to take abstract because interface always contains abstract methods only
}
class B1 implements A1{
    public void demo(){
        System.out.println("Hello demo");
    }
    public void java(){
        System.out.println("Hello java");
    }
}
public class interface1 {
    static void main(String[] args) {
        A1 obj=new B1();  //by the reference of interface we create object
        obj.demo();
        obj.java();

    }
}
