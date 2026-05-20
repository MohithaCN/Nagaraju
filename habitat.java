class Animal{
    String color;
    Animal(String color){
        this.color=color;
    }
    public void d1(){
        System.out.println(color);
    }
}
class Animal1 extends Animal{
    String name;
    int age;
    Animal1(String color,String name,int age){
        super(color);
        this.name=name;
        this.age=age;
    }
    public void d2(){
        System.out.println(color+" "+name+" "+age);
    }
}
class Animal2 extends Animal1{
    String breed;
    Animal2(String color,String name,int age,String breed){
        super(color,name,age);
        this.breed=breed;
    }
    public void d3(){
        System.out.println(color+" "+name+" "+age+" "+breed);
    }
}
public class habitat {
    public static void main(String[] args){
        Animal2 ob=new Animal2("White","pappy",4,"shih Tzu");
        ob.d1();
        ob.d2();
        ob.d3();
    }
}
