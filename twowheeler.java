class Vehicle
{
    int no_of_wheels;
    String fuel_type;
     Vehicle(int no_of_wheels,String fuel_type){
         this.no_of_wheels=no_of_wheels;
         this.fuel_type=fuel_type;
     }
     public void D1()
     {
         System.out.println(no_of_wheels+" "+fuel_type);
     }
}
class Bike extends Vehicle
{
    String color;
    Bike(String color,int no_of_wheels,String fuel_type)
    {
        super(no_of_wheels,fuel_type);
        this.color=color;
    }
    public void D2()
    {
        System.out.println(color+" "+ no_of_wheels+" "+ fuel_type);
    }
}
class Rider extends Bike
{
    int price;
    Rider( int price,String color,int no_of_wheels,String fuel_type)
    {
        super(color,no_of_wheels,fuel_type);
        this.price=price;
    }
    public void D3()
    {
        System.out.println(color+" "+price+" "+no_of_wheels+" "+fuel_type);
    }
}
public class twowheeler {
    public static void main(String[] args){
        Rider obj1=new Rider(12000,"red",2,"petrol");
        obj1.D1();
        obj1.D2();
        obj1.D3();
    }
}
//we must take all features from grandparent to parent with parent features and parent to child with child features.
//no need to declare super class details in subclass as a instant variable