interface C1
{
    void c1details(String cname,String address);
}
interface C2 extends C1{
    void c2details(String ename,String roll,double salary);
}
interface C3 extends C1{
    void c3details(String dname,int  no_of_dept);
}
class M1 implements C3{
    public void c1details(String cname,String address){
        System.out.println(cname+" "+address);
    }
    public void c3details(String dname,int  no_of_dept) {
         System.out.println(dname+" "+no_of_dept);
    }
}
class M2 implements C2{
    public void c1details(String cname,String address){
        System.out.println(cname+" "+address);
    }
    public void c2details(String ename,String roll,double salary) {
        System.out.println(ename+" "+roll+" "+salary);
    }
}
public class intertance5 {
    static void main(String[] args) {
        M1 obj1=new M1();
        obj1.c1details("mahima","Mandya");
        obj1.c3details("chandu",4);
        M2 obj2=new M2();
        obj2.c1details("manya","Mysore");
        obj2.c2details("niki","software developer",20000);

    }
}
