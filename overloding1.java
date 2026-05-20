class maths{
    public void Area(int s){
        System.out.println("Area of Squre: "+(s*s));
    }
    public int Area(int l,int b){
        return l*b;
    }
    public void Area(float r){
        System.out.println("Area of Circle: "+(3.142*r*r));
    }
}
public class overloding1 {
    static void main(String[] args) {
        maths obj = new maths();
        obj.Area(12);
        int m=obj.Area(12,3);
        System.out.println("the Area of retangle: "+(m));
        obj.Area(2.3f);
    }
}
