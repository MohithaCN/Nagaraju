class Zomato extends Thread{
        public void run ()
      {
          for(int i=0;i<5;i++){
        System.out.println("You order in Zomato");
      }
    }
}
class Swiggy extends Thread{
        public void run ()
        {
            for(int i=0;i<5;i++){
            System.out.println("You order in Swiggy");
        }
    }
}
public class Multithread1{
    static void main(String[] args) {
        Zomato obj1=new Zomato();
        Swiggy obj2=new Swiggy();
        obj1.start();
        obj2.start();
    }
}