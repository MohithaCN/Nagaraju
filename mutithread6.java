class user extends Thread{
    String id;
    String name;
    String source;
    String dest;
    double price;
    int avacap;
    user(String id, String name, String source, String dest, double price, int avacap){
        this.id=id;
        this.name=name;
        this.source=source;
        this.dest=dest;
        this.price=price;
        this.avacap=avacap;
    }
    public void run(){
        System.out.println("Waiting for captain");
        try{
            Thread.sleep(5000);
        } catch (Exception e) {
            System.out.println(e);
        }
        if(avacap>0){
            System.out.println("The name of caption "+name);
        }else {
            System.out.println("No caption assigned");
        }
        System.out.println(id+" "+source+" "+dest+" "+price+" "+avacap);
    }

}
class captain extends Thread{
    String id;
    String name;
    String app;
    captain(String id,String name,String app){
        this.id=id;
        this.name=name;
        this.app=app;
    }
    public void run(){
        System.out.println("Waiting for user");
        try {
            Thread.sleep(4000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        if(app=="UBER"){
            System.out.println("accepted the request");
        }else {
            System.out.println("Waiting for Another User");
        }
        System.out.println(id+" "+name+" "+app);
    }
}
class cab extends Thread{
    String cabname;
    int no_of_seat;
    String type;
    cab(String cabname,int no_of_seat,String type){
        this.cabname=cabname;
        this.no_of_seat=no_of_seat;
        this.type=type;
    }
    public void run(){
        System.out.println("Waiting for passengers");
        if(type=="AC"){
            System.out.println("Good for summer");
        }else{
            System.out.println("Price may be less");
        }
        System.out.println(cabname+" "+no_of_seat+" "+type);
    }
}
public class mutithread6 {
    static void main(String[] args) {
        user obj1=new user("123AD","Niki","Mandya","Mysore",1500,3);
        captain obj2=new captain("345MV","Bindu","Rapio");
        cab obj3=new cab("Mycab",5,"AC");
        obj1.start();
        obj2.start();
        obj3.start();
    }
}
