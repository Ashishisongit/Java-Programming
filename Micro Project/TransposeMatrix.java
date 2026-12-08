import java.util.*;
public class TransposeMatrix {
    static int[][] transpose(int m[][]){
        int mT[][]=new int [m[0].length][m.length];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                mT[j][i]=m[i][j];
            }
        }
        return mT;
    }
        public static void main(String [] args){
    Scanner s = new Scanner(System.in);
    System.out.print("Enter Rows: ");
    int m = s.nextInt();
    System.out.print("Enter Columns: ");
    int n = s.nextInt();
    int matrix[][] = new int[m][n];
    for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[0].length; j++) {
        System.out.print("Enter Element " + (i +","+j) + " : ");
        matrix[i][j] = s.nextInt();
    }
    }
    System.out.println( "Actual Matrix : ");
     for (int i = 0; i < matrix.length; i++) {
        for (int j = 0; j < matrix[0].length; j++) {
            System.out.print(matrix[i][j]+" ");
        }
        System.out.println();
     }
    matrix=transpose(matrix);
      System.out.println( "Transpose of Matrix : ");
     for (int i = 0; i < matrix.length; i++) {
        for (int j = 0; j < matrix[0].length; j++) {
            System.out.print(matrix[i][j]+" ");
        }
        System.out.println();
     }
    s.close();
        }
}
