 abstract class vehicle
 {
    public abstract void start();
}
class Car extends vehicle
{
    public void start()
    {
        System.out.println("Car in rest");
    }
}
 class Motorcycle extends vehicle
 {
     public void start()
     {
         System.out.println("Motorcycle in rest");
     }
 }
 public class abstract4
{
    static void main(String[] args)
    {
    Car obj1=new Car();
    obj1.start();
    Motorcycle obj2=new Motorcycle();
    obj2.start();
    }
}
