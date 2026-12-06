import java.util.*;

public class shortestpath {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = new String();
        System.out.print("Enter the String of Directions (Eg : WNEENSSWW ) : ");
        int x=0,y=0;
        s = sc.next();
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i)=='W'){
                x--;
            }
            else if(s.charAt(i)=='E'){
                x++;
            } 
            else if(s.charAt(i)=='N'){
                y++;
            }
            else if(s.charAt(i)=='S'){
                y--;
            }
        }
        double a=Math.pow(x, 2);
        double b=Math.pow(y, 2);
        System.out.println(Math.sqrt(a+b));
    }
}
