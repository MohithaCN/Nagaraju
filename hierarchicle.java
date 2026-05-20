class A      //parent
{
    public void adetails()
    {
        System.out.println("The parent of two children");
    }
}
class B extends A   //child 1
{
    public void bdetails()
    {
     System.out.println("The child1 of A learn java");
    }

}
class C extends A
{       //child2
    public void cdetails()
    {
    System.out.println("The child2 of A learn react");
    }
}
public class hierarchicle
{
    public static void main(String[] args)
    {
        B op=new B();
        op.adetails();
        op.bdetails();
        C opj =new C();
        opj.adetails();
        opj.cdetails();
    }
}
//hierarchical means same parent for 2 or more child