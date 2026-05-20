class Bank
{
    String IFSC;
    Bank(String IFSC)
    {
        this.IFSC=IFSC;
    }
    public void demo1(){
        System.out.println(IFSC);
    }

}
class person1 extends Bank{
    String Name;
    String Adress;
    person1(String Name,String Adress,String IFSC){
        super(IFSC);
        this.Name=Name;
        this.Adress=Adress;
    }
    public void demo2(){
        System.out.println(Name+" "+Adress+" "+IFSC);
    }
}

class person2 extends Bank{
    String Name;
    String Accno;
    person2(String Name,String Accno,String IFSC){
        super(IFSC);
        this.Name=Name;
        this.Accno=Accno;
    }
    public void demo3()
    {
        System.out.println(Name+" "+Accno+" "+IFSC);
    }
}
public class hierarchical2 {
    public static void main(String[] args)
    {
        person1 obj=new person1("Mohitha","Mandya","abc123");
        obj.demo2();
        obj.demo1();
        person2 obj1=new person2("chandana","SBI1234","ABC123");
        obj1.demo3();
        obj1.demo1();
    }
}
//hierarchical using methods and constructor