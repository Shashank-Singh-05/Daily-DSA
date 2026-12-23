import java.util.Scanner;
public class BAlternatingCurrent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
 
        char[] stack = new char[s.length()];
        int top = -1;
 
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
 
            if (top >= 0 && stack[top] == current) top--;
            else stack[++top] = current;
        }
 
        if (top == -1) System.out.println("Yes");
        else  System.out.println("No");
        
    }
}