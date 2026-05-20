abstract class demo1
{
    abstract void message(String m);    //abstract method used in inherit class
    public void sucess()                 //normal method no need to used in inherit class
    {
        System.out.println("Data sent sucessfully");
    }
}
class demo2 extends demo1
{
    public void message(String m)     //it's from abstract class
    {
        System.out.println(m+" message sent");
    }
}
public class abstarct2
{
    static void main(String[] args)
    {
        demo2 obj= new demo2();
        obj.message("Hello"); //abstract class
        obj.sucess();//normal so not declared in inherit class it's by default like parent to child
    }
}
