//array out of bound

public class Exception2 {
    static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};//array 0-4
        try {
            System.out.println(a[8]);
        }
        catch (ArithmeticException e) {
            System.out.println("Its for numbers sign for char or String");// it's not an exception for above code
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array size most be decreased");//it's a exception for above code
        }
        catch (Exception e){
            System.out.println("h"); // it's not an exception for above code so it's not displayed as o/p
        }
        finally {
            System.out.println("hai");
        }
    }
}
