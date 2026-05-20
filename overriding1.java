class icic{
    public double interest(){
        return 9.5;
    }
}
class vechicleloan extends icic{
   // public double interest() {
        //return 7.5;
   // }
}
class educationloan extends icic{
    public double interest(){
        return 0.5;
    }
}
class personal extends icic{
    public double interest(){
        return 12.5;
    }
}
public class overriding1 {
    static void main(String[] args) {
        vechicleloan obj= new vechicleloan();
        double m=obj.interest();
        System.out.println("vechicle loan: "+m);
        educationloan obj1= new educationloan();
        double n=obj1.interest();
        System.out.println("education loan: "+n);
        personal obj2= new personal();
        double v=obj2.interest();
        System.out.println("personal loan: "+v);
        System.out.println("personal loan"+obj2.interest());//another method
    }
}
//here we doesnot use @override keyword its by default