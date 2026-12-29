import java.util.*;
public class DBlackboards {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt(), m = sc.nextInt();
            Long[] a = new Long[n];
            Long[] b = new Long[m];
            for (int i = 0; i < n; i++) a[i] = sc.nextLong();
            for (int i = 0; i < m; i++) b[i] = sc.nextLong();
 
            Arrays.sort(a, Collections.reverseOrder());
            Arrays.sort(b, Collections.reverseOrder());
 
            long[] pa = new long[n + 1], pb = new long[m + 1];
            for (int i = 0; i < n; i++) pa[i + 1] = pa[i] + a[i];
            for (int i = 0; i < m; i++) pb[i + 1] = pb[i] + b[i];
 
            long ans = Long.MIN_VALUE;
            for (int i = 1; i <= Math.min(n, m); i++) {
                ans = Math.max(ans, 2 * pa[i - 1] + a[i - 1] + 2 * pb[i]);
                ans = Math.max(ans, 2 * pb[i - 1] + b[i - 1] + 2 * pa[i]);
                if (i < n) ans = Math.max(ans, 2 * pa[i] + a[i] + 2 * pb[i]);
                if (i < m) ans = Math.max(ans, 2 * pb[i] + b[i] + 2 * pa[i]);
            }
            System.out.println(ans);
        }
    }
}