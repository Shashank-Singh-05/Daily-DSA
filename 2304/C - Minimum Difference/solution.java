import java.io.*;
import java.util.*;
public class CMinimumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int s = sc.nextInt();
            int minSum = n * (n + 1) / 2;
 
            if (s < minSum) {
                out.println(-1);
                continue;
            }
            int extra = s - minSum;
            int addAll = extra / n;
            int left = extra % n;
 
            for (int i = 1; i <= n; i++) {
                int num = i + addAll;
                if (i > n - left)
                    num++;
                if (i > 1)
                    out.print(' ');
                out.print(num);
            }
            out.println();
        }
        out.flush();
    }
}