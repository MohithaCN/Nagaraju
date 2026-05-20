public class Marray1  {
    static void main(String[] args) {
        int array[][]={    //int[][] array={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        for (int i=0;i< array.length;i++) {     //i<3
            for (int j = 0; j < 3; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
