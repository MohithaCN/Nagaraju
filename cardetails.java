class car{
    String color;
    double price;
    car(String color,double price){
        this.color= color;
        this.price=price;
    }
    public void A(){
        System.out.println(color+" "+price);
    }
}
class BMW extends car{
    BMW(String color,double price){
        super(color, price);
    }
    public void B(){
        System.out.println(color+" "+price);
    }
}
class AUDI extends car{
    AUDI(String color,double price){
        super(color, price);
    }
    public void B(){
        System.out.println(color+" "+price);
    }
}



public class cardetails {
    public static void main(String[] args){
        BMW obj1=new BMW("red",100000);
        obj1.A();
        obj1.B();
        AUDI obj2=new AUDI("green",20000);
        obj2.A();
        obj2.B();

    }
}
