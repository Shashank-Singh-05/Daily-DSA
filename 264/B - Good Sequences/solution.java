import java.util.*;
public class BGoodSequences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
 
        int[] dp = new int[100001];
        int[] f = new int[10];
        int ans = 1;
 
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            int t = x, k = 0;
 
            for (int p = 2; p * p <= t; p++) {
                if (t % p == 0) {
                    f[k++] = p;
                    while (t % p == 0) t /= p;
                }
            }
            if (t > 1) f[k++] = t;
 
            int best = 1;
            for (int j = 0; j < k; j++) {
                best = Math.max(best, dp[f[j]] + 1);
            }
            for (int j = 0; j < k; j++) {
                dp[f[j]] = best;
            }
            ans = Math.max(ans, best);
        }
        System.out.println(ans);
    }
}