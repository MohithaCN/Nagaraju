class outer
{
    class inner
    {
        void demo() {

            System.out.println("Hello");
        }
    }
}
public class innerclass1
{
    static void main(String[] args) {
        outer o=new outer();
        outer.inner i=o.new inner();
        i.demo();
    }
}
