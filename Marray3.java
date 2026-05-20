import java.util.Scanner;

//addition of 2 matrix
public class Marray3 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and col ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int d[][] = new int[r][c];
        int a[][] = new int[r][c];
        int b[][] = new int[r][c];
        System.out.println("Enter the elements of first matrix");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the elements of second matrix");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                b[i][j] = sc.nextInt();
            }
        }
        System.out.println("Multiplication of matrix");

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                d[i][j]=0;
                for (int k = 0; k < c; k++) {
                    d[i][j] = d[i][j]+a[i][k]*b[k][j];
                }
            }
        }
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {

                System.out.print(d[i][j] + " ");
            }
            System.out.println();

        }

    }
}