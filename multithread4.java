class zepto extends Thread{
    String id;
    String pname;
    int price;
    zepto(String id,String pname,int price){
        this.id=id;
        this.pname=pname;
        this.price=price;
    }
    public void run(){
        System.out.println("order conformed  from zepto "+id);
        try {
            Thread.sleep(5000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("orderd packed from zepto");
        try {
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("out for delivery zepto");
        try {
            Thread.sleep(5000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("product of zepto");
        System.out.println(pname+ " " +price);

    }
}
class imart extends Thread{
    String id;
    String pname;
    int quantity;
    imart(String id,String pname,int quantity){
        this.id=id;
        this.pname=pname;
        this.quantity=quantity;
    }
    public void run(){
        System.out.println("order conformed imart "+id);
        try {
            Thread.sleep(5000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("orderd packed from imart");
        try {
            Thread.sleep(3000);
        }catch (Exception e)
        {
            System.out.println(e);
        }
        System.out.println("out for delivery from imart");
        try {
            Thread.sleep(5000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("product of imart");
        System.out.println(pname+" "+quantity);

    }
}
class bigbasket extends Thread{
    String id;
    String pname;
    int weight;
    bigbasket(String id,String pname,int weight){
        this.id=id;
        this.pname=pname;
        this.weight=weight;
    }
    public void run(){
        System.out.println("order conformed bigbasket "+id);
        try {
            Thread.sleep(5000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("orderd packed form bigbasket");
        try {
            Thread.sleep(3000);
        }catch (Exception e)
        {
            System.out.println(e);
        }
        System.out.println("out for delivery from bigbasket");
        try {
            Thread.sleep(5000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("product from bigbasket");
        System.out.println(pname+" "+weight);

    }
}

class game1 extends Thread{
    String id;
    String gname;
    game1(String id,String gname){
        this.id=id;
        this.gname=gname;
    }
    public void run() {
        System.out.println("game code " + id);
        try {
            Thread.sleep(5000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("game Started");
        try {
            Thread.sleep(3000);
        }catch (Exception e)
        {
            System.out.println(e);
        }
        System.out.println("out try again");
        try {
            Thread.sleep(5000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("game name");
        System.out.println(gname);

    }
}
public class multithread4 {
    static void main(String[] args) {
        zepto z=new zepto("1Ac2","Apple",200);
        z.start();
        imart i=new imart("12bs","Mango",1);
        i.start();
        bigbasket b=new bigbasket("567BM","Graphs",50);
        b.start();
        zepto z1=new zepto("90NM","chocalate",200);
        z1.start();
        game1 g=new game1("C001","Ludo");
        g.start();
    }
}
