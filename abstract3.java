abstract class bank
{
    int tid;
    double amount;
    bank(int tid,double amount)    //const
    {
        this.tid=tid;
        this.amount=amount;
    }
    public void done1(){      //method to const
        System.out.println(tid+" "+amount);
    }
    abstract void display();       //abstract method
    public void success(){         //normal method
        System.out.println("Amount sent Sucessfu");
    }
}
class store extends bank{
    String sname;
    store(int tid,double amount,String sname){
        super(tid,amount);
        this.sname=sname;
    }
    public void done2(){
        System.out.println(tid+" "+amount+" "+sname);
    }
    public void display(){
        System.out.println("displayed successfully");
    }
}
class refound extends bank
{
    String demo;
    refound(int tid,double amount,String demo){
        super(tid,amount);
        this.demo=demo;
    }

    void display(){
        System.out.println("Not displayed");
    }
    public void done3(){
        System.out.println(tid+" "+amount);
    }
}
public class abstract3
{
    static void main(String[] args)
    {
        store obj1= new store(1234,120000,"java");
        obj1.display();
        obj1.success();
        obj1.display();
        obj1.done1();
        obj1.done2();
        refound obj2= new refound(4567,230000,"react");
        obj2.display();
        obj2.done3();
    }
}
