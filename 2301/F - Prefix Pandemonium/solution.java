import java.util.*;
public class FPrefixPandemonium {
    static final long MOD = 998244353;
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            long m = sc.nextLong();
 
            int rem = k - n; // extra elements after placing 1 in each array
            long[] dp = new long[rem + 1];
            dp[0] = 1; // base case: 0 extra elements
 
            long ans = 1; // ways to pick the first element of all n arrays
            for (int i = 1; i <= n; i++) {
                long val = m - i + 1; // valid choices when r arrays are active
                ans = ans * val % MOD;
 
                // add extra elements while r arrays are active
                for (int j = 1; j <= rem; j++) {
                    dp[j] = (dp[j] + dp[j - 1] * val) % MOD;
                }
            }
 
            // multiply initial choices by ways to place remaining elements
            System.out.println(ans * dp[rem] % MOD);
        }
    }
}