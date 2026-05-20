class parent{
    public void demo(String a){
        System.out.println("parent mobile"+a);
    }
}
class child1 extends parent{
    /*Override   //if we don't mention it is default
    public void demo(String a){
        System.out.println("the child mobile"+a);
    }*/

}
public class overriding {
    static void main(String[] args) {
        child1 ob=new child1();
        ob.demo("iphone");

    }
}
