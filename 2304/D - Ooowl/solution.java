import java.io.*;
import java.util.*;
public class DOoowl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt(), k = sc.nextInt();
            String s = sc.next();
            int l = s.lastIndexOf('l'), o = 0, a = 0;
            if (s.charAt(0) == 'o')
                o = 1;
 
            for (int j = 1; j < n - 1; j++) {
                int r = k;
                if (s.charAt(j) != 'w')
                    r--;
                if (j >= l)
                    r--;
                if (r >= 0 && o + r > 0)
                    a = Math.max(a, Math.min(j, o + r) + 2);
                if (s.charAt(j) == 'o')
                    o++;
            }
            out.println(a);
        }
        out.flush();
    }
}