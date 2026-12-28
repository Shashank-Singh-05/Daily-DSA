import java.util.*;
public class CLittleAlawnSPuzzle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int MOD = 1_000_000_007;
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] next = new int[n + 1];
 
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            for (int i = 0; i < n; i++) next[a[i]] = sc.nextInt();
 
            boolean[] vis = new boolean[n + 1];
            long ans = 1;
            for (int i = 1; i <= n; i++) {
                if (!vis[i]) {
                    ans = (ans * 2) % MOD;
                    int cur = i;
                    while (!vis[cur]) {
                        vis[cur] = true;
                        cur = next[cur];
                    }
                }
            }
            System.out.println(ans);
        }
    }
}