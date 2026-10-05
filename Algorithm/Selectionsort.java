import java.util.*;
public class Selectionsort {
    public static void select(int []a) {
        int temp;
        for (int i = 0; i < a.length-1; i++) {
            int minPos=i;
            for (int j = i+1; j < a.length; j++) {
                if(a[minPos]>a[j]){ // changing the sign > to < will 
                                    // sort the arr in desc order  
                    minPos=j;
                }
            }
             temp=a[minPos];
            a[minPos]=a[i];
            a[i]=temp;
        }

    }
        public static void main(String [] args){
            Scanner s = new Scanner(System.in);
            System.out.print("Enter the Length of array : ");
            int n = s.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < arr.length; i++) {
                System.out.print("Enter Element " + (i + 1) + " : ");
                arr[i] = s.nextInt();
            }
             select(arr);
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]+" ");
            }
            s.close();
        }
}
