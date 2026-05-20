abstract class demo
{
    abstract void java();
    abstract void react();
}
class abhi extends demo
{
    public void java(){       //abstract method
        System.out.println("Hello Java");
    }
    public void react(){         //abstract method
        System.out.println("Hello react");
        }
    public void Python(){       //not related to abstract class
        System.out.println("Hello python");
    }
}
public class abstract1
{
    static void main(String[] args) {
        abhi obj=new abhi();
        obj.java();
        obj.react();
        obj.Python();

    }
}
//its compalsoury to take abstract method in inherit class