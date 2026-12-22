import java.util.*;
public class AFoxAndSnake {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt(), m = s.nextInt();
 
        String a = "#".repeat(m);
        String b = ".".repeat(m - 1) + "#";
        String c = "#" + ".".repeat(m - 1);
 
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 1) {
                System.out.println(a);
            } else if (i % 4 == 2) {
                System.out.println(b);
            } else {
                System.out.println(c);
            }
        }
    }
}