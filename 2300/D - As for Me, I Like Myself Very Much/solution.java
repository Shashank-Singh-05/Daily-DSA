import java.util.*;
public class DAsForMeILikeMyselfVeryMuch {
    static final long MOD = 998244353L;
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            long m = sc.nextLong();
 
            long[] b = new long[n];
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextLong();
            }
            long ans = 1;
            for (int i = 0; i < n; i++) {
                long c = Math.min(i, m - b[i]) + 1;
                ans = (ans * c) % MOD;
            }
            System.out.println(ans);
        }
    }
}