import java.util.*;

public class StairCaseSearch {
    static boolean search(int m[][], int k) {
        int row = m.length - 1, col = 0;
        while (col < m[0].length && row >= 0) {
            if (m[row][col] == k) {
                System.out.println("Element Found at " + row + "," + col);
                return true;
            } else if (k < m[row][col]) {
                row--;
            } else {
                col++;
            }
        }
        System.out.println("Key not Found !");
        return false;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Sorted Matrix :");
        System.out.print("Enter Rows: ");
        int m = s.nextInt();
        System.out.print("Enter Columns: ");
        int n = s.nextInt();
        int matrix[][] = new int[m][n];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print("Enter Element " + (i + "," + j) + " : ");
                matrix[i][j] = s.nextInt();
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        System.out.print("Enter the Key To Search From Above Sorted Matrix : ");
        int k=s.nextInt();
        s.close();
        search(matrix, k);
        s.close();
    }
}
