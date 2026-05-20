class grandfather//class
{
    public void Demo1() //method
    {
        System.out.println("Grand parent");
    }

}
class father extends grandfather
{
    public void Demo2()
    {
        System.out.println("Both parent and child");
    }

}
class child extends father
{
    public void Demo3()
    {
        System.out.println("Child");
    }

}
public class Multiinheritance
{
    public static void main(String[] args){  //main method
        child obj=new child();//we create obj for child so we can access grandfather and father
        obj.Demo1();
        obj.Demo2();  //to access methods
        obj.Demo3();

    }
}
