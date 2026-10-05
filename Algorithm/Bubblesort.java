import java.util.*; 
public class Bubblesort {

    public static void bubble(int []a){
        int temp=0;
        for (int i = 0; i < a.length-1; i++) {
            for (int j = 0; j < a.length-1-i; j++) {
                if(a[j]>a[j+1]){
                    temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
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
                bubble(arr);
                System.out.println("Sorted Array : ");
                for (int i = 0; i < arr.length; i++) {
                    System.out.print(arr[i]+" ");
                }
            s.close();
        }
}
