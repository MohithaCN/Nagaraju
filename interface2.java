interface A2{
    static void dog(String color){
        System.out.println(color);   //only default and static methods as body
    }
    default void person(String name,int age){
        System.out.println(name+" "+age);   //only default and static methods as body
    }
}
class B2 implements A2{
    public void person(String name,int age){    //it's a default method in interface so we need to implements as class to create obj
        System.out.println(name+" "+age);
    }
}
public class interface2 {
    static void main(String[] args) {
      A2.dog("brown");  //no need of obj for static methods
      A2 obj=new B2();
      obj.person("bindu",21);
    }
}
