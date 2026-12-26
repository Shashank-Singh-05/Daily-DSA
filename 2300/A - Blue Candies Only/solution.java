import java.util.*;
public class ABlueCandiesOnly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int opr = 0;
            String s = sc.next();
 
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == 'R') {
                    opr++;
                    i++;
                }
            }
            System.out.println(n - opr);
        }
    }
}