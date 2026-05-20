//multithreading with interface Runnable

class Zomato2 implements Runnable{
    public void run ()
    {
        for(int i=0;i<5;i++){
            System.out.println("You order in Zomato");
        }
    }
}
class Swiggy2 implements Runnable{
    public void run ()
    {
        for(int i=0;i<5;i++){
            System.out.println("You order in Swiggy");
        }
    }
}
public class Multithread3{
    static void main(String[] args) {
        Zomato2 obj1=new Zomato2();
        Swiggy2 obj2=new Swiggy2();
        Thread t1=new Thread(obj1);  // using thread
        Thread t2=new Thread(obj2);
        t1.start();
        try {                            // to handle the exception
            Thread.sleep(5000);    //usually sleep for 5m
        }
        catch (Exception e){
            System.out.println(e);
        }
        t2.start();
    }
}
