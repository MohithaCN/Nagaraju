class product{
String name;
double price;
product(String name,double price){
    this.name= name;
    this.price=price;
}
public void prodoutd(){
    System.out.println(name+" "+price);
}
}
class electronics extends product{
    electronics(String name,double price){
        super(name, price);
    }
    public void electronicsd(){
        price = price*10/100;
        System.out.println(name+" "+price);
    }
}
class grosorice extends product{
    grosorice(String name,double price){
        super(name, price);
    }
    public void grosoriced(){
        price = price*0.5;//price=price*5/100
        System.out.println(name+" "+price);
    }
}
class fasion extends product{
    fasion(String name,double price){
        super(name, price);
    }
    public void fasiond(){
        price = price*0.15;//price=price*15/10
        System.out.println(name+" "+price);
    }
}
public class flipkart {
    public static void main(String[] args){
        electronics obj1= new electronics("watch",1200);
        obj1.electronicsd();
        obj1.prodoutd();
        grosorice obj2=new grosorice("flour",1000);
        obj2.grosoriced();
        obj2.prodoutd();
        fasion obj3=new fasion("dress",2000);
        obj3.fasiond();
        obj3.prodoutd();
    }
}
