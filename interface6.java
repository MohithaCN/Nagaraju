interface fruit{
    void apple(String color,int price);
    void mango(String name,int price);
    static void apple1() {
        System.out.println("Very tasty");
    }
    default void mango1(){
        System.out.println("the tast is in  anotherlevel");
        }
}
class java implements fruit{
    public void apple(String color,int price){
        System.out.println(color+" "+price);
    }
   public void mango(String name,int price){
       System.out.println(name+" "+price);
    }
    public void mango1(){
    }
}
public class interface6 {
    static void main(String[] args) {
        fruit obj=new java();
        obj.apple("green",120);
        obj.mango("mandya mango",160);
        obj.mango1();
        fruit.apple1();
    }
}
