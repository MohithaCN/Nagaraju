class product1
{
    String name;
    double price;
    product1(String name,double price)
    {
        this.name= name;
        this.price=price;
    }
    public double  produtd()
    {
        return price;

    }
}
class electronics1 extends product
{
    electronics1(String name,double price)
    {
        super(name, price);

    }
    public double electronicsd()
    {
        return price*0.10;
    }
}
class grosorice1 extends product
{
    grosorice1(String name,double price)
    {
        super(name, price);
    }
    public double grosoriced()
    {
        return price*0.5;//price=price*5/100
    }
}
class fasion1 extends product
{
    fasion1(String name,double price)
    {

        super(name,price);
    }
    public double fasiond()
    {
        return price*0.15;//price=price*15/10
    }
}
public class flip
{
    public static void main(String[] args)
    {
        electronics1 obj1= new electronics1("watch",25000);
        obj1.prodoutd();
        double m=obj1.electronicsd();
        System.out.println(m);
        grosorice1 obj2= new grosorice1("flour",500);
        obj2.prodoutd();
        double n=obj2.grosoriced();
        System.out.println(n);
        fasion1 obj3=new fasion1("dress",15000);
        obj3.prodoutd();
        double v= obj3.fasiond();
        System.out.println(v);
    }
}
//we need not give anything inside method paranthese
//in main method we need to create obj with parameterlist and signed values
//if we create a method with different like(int,float etc) datatype we use return keyword in method in main method we cannot call it directly so we need to asign it to different character as above we use n,m,v.
