class outer1
{
    private class inner1
    {
        void demo3() {
            System.out.println("Hello");
        }
    }
    void Stack(){   //method to access private class
        inner1 i2=new inner1();
         i2.demo3();
    }
}


public class inner2 {
    static void main(String[] args) {
        outer1 obj1=new outer1();
        obj1.Stack();
    }
}
