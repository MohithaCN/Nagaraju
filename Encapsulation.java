class abcd{
    private String pname="Apple";
    private int pprice=100;
    public String getpname(){
        return pname;
    }
    public int getpprice(){
        return pprice;
    }
    public void setpname(String pname){
        this.pname=pname;
    }
    public void setpprice(int pprice){
        this.pprice=pprice;
    }

}
public class Encapsulation {
    static void main(String[] args) {
        abcd obj=new abcd();
       System.out.println(obj.getpname());
        System.out.println(obj.getpprice());
        obj.setpname("mango");
        System.out.println(obj.getpname());
        obj.setpprice(150);
        System.out.println(obj.getpprice());
    }
    }

