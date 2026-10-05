import java.util.*;
public class Insertionsort {
    public static void Insert(int []a) {
        for (int i = 0; i < a.length; i++) {
           int curr=a[i],prev=i-1;
           while(prev>=0 && a[prev] > curr){
            a[prev+1]=a[prev];
            prev--;
           }
            a[prev+1]=curr;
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
             Insert(arr);
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]);
                if(i!=arr.length-1){
                    System.out.print(" -> ");
                }
            }
            s.close();
        }
}
