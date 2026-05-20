//multithreading with interface Runnable

class Zomato1 implements Runnable{
    public void run ()
    {
        for(int i=0;i<5;i++){
            System.out.println("You order in Zomato");
        }
    }
}
class Swiggy1 implements Runnable{
    public void run ()
    {
        for(int i=0;i<5;i++){
            System.out.println("You order in Swiggy");
        }
    }
}
public class Multiinterface2{
    static void main(String[] args) {
        Zomato1 obj1=new Zomato1();
        Swiggy1 obj2=new Swiggy1();
        Thread t1=new Thread(obj1);  // using thread
        Thread t2=new Thread(obj2);
        t1.start();
        t2.start();
    }
}