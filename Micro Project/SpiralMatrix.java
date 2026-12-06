import java.util.Scanner;

public class SpiralMatrix {
    static void spiral(int m[][]) {
        int startR=0,startC=0;
        int endR=m.length-1,endC=m[0].length-1;
        while(startR<=endR && startC<=endC){
            //top
            for (int j = startC; j <= endC; j++) {
                System.out.print(m[startR][j]+" ");
            }
            //right
            for (int i = startR+1; i <= endR; i++) {
                System.out.print(m[i][endC]+" ");
            }
            //bottom
            for (int j = endC-1; j >= startC; j--) {
                if(startR==endR){
                    break;
                }
                System.out.print(m[endR][j]+" ");
            }
            //left
            for (int i = endR-1; i >= startR+1; i--) {
                if(startC==endC){
                    break;
                }
                System.out.print(m[i][startC]+" ");
            }
            startR++;
            startC++;
            endR--;
            endC--;
        }
    }

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int m = 4, n = 3;
        int matrix[][] = new int[m][n];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j]=s.nextInt();
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                // matrix[i][j]=s.nextInt();
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        spiral(matrix);
    }
}
