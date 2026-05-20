class A3{
    void demo()
    {
        class B1
        {
            void Abhi()
            {
                System.out.println("Hello Abhi");
            }
        } B1 obj=new B1();
        obj.Abhi();
        }
}
public class methodlocalnest {
    static void main(String[] args) {
        A3 obj2=new A3();
        obj2.demo();
    }
}
