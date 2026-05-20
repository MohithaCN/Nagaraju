class university
{
    String uname;
    university(String uname){
        this.uname=uname;
    }
    public void Demo1(){
        System.out.println(uname);
    }

}
class collage1 extends university{
    String cname;
    String address;
    collage1( String uname,String cname,String address){
        super(uname);
        this.cname=cname;
        this.address=address;
    }
    public void Demo2(){
        System.out.println(uname+" "+cname+" "+address);
    }
}
class collage2 extends university{
    String cname;
    int no_of_dept;
    collage2(String cname, String uname,int no_of_dept){
        super(uname);
        this.cname=cname;
        this.no_of_dept=no_of_dept;
    }
    public void Demo3(){
        System.out.println(uname+" "+cname+" "+no_of_dept);
    }
}
class collage3 extends university{
    String cname;
    int no_of_student;
    collage3(String cname, String uname,int no_of_student){
        super(uname);
        this.cname=cname;
        this.no_of_student=no_of_student;
    }
    public void Demo4(){
        System.out.println(uname+" "+cname+" "+no_of_student);
    }
}
public class hierarchicle3 {
    public static void main(String[] args)
    {
        collage1 obj1=new collage1("VTU","CIT","Mandya");
        obj1.Demo1();
        obj1.Demo2();
        collage2 obj2=new collage2("JSS","VTU",5);
        obj2.Demo1();
        obj2.Demo3();
        collage3 obj3=new collage3("MRIT","VTU",500);
        obj3.Demo1();
        obj3.Demo4();
    }
}
