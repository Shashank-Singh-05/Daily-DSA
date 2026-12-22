import java.util.*;
public class BTheLastPiece {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            String s = sc.next();
            if (s.endsWith("L")) {
                System.out.println(-1);
                continue;
            }
            long n = 1;
            for (int i = s.length() - 1; i >= 0; i--) {
                if (s.charAt(i) == 'S') {
                    n = n + n + 1;
                } else {
                    n = n + 1;
                }
            }
            System.out.println(n);
        }
    }
}