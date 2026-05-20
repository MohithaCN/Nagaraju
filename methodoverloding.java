class abc{
    public void add(int a,int b){   //in same class abc we create same method add with different parameter
        System.out.println(a+b);
    }
    public void add(int a,int b,int c){
        System.out.println(a+b+c);
    }
}
public class methodoverloding {
    public static void main(String[] args) {
        abc obj =new abc();
        obj.add(4,7,6);//obj.add(4,5) it access 1nd one
    }
}
