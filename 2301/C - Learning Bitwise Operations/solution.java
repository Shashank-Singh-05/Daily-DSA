import java.util.*;
public class CLearningBitwiseOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int[] c = new int[1 << 20];
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
 
            int f = 0, ans = 0;
            for (int b = 19; b >= 0; b--) {
                int m = f | (1 << b);
                boolean ok = false;
                for (int x : a) {
                    if (++c[x & m] >= k) ok = true;
                }
                for (int x : a) {
                    c[x & m] = 0;
                }
                if (ok) f = m;
                else ans |= 1 << b;
            }
            System.out.println(ans);
        }
    } 
}       