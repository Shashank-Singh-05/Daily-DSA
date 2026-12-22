import java.util.*;
public class BHistogramUgliness {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n + 2];
 
            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextLong();
            }
 
            long ans = 0;
            for (int i = 0; i <= n; i++) {
                ans += Math.abs(a[i] - a[i + 1]);
            }
 
            for (int i = 1; i <= n; i++) {
                long m = Math.max(a[i - 1], a[i + 1]);
                if (a[i] > m) {
                    ans -= (a[i] - m);
                }
            }
            System.out.println(ans);
        }
    }
}