class x{
    public void config(String ram,String brand,long cost){
        System.out.println("parent: "+ram+" "+brand+" "+cost);
    }
}
class y extends x{

}
public class overriding2 {
    static void main(String[] args) {
        y obj=new y();
        obj.config("12G","oppo",11000);

    }
}
