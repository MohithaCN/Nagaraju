 abstract class Z
 {
    abstract void demo();
 }
 public class anonymousnest1
 {
     static void main(String[] args)
     {
         Z obj=new Z()
         {             //anonymous calss No class name,abstract the method demo
             void demo()
             {
                 System.out.println("Java developer");
             }
         };
         obj.demo();
     }
}
