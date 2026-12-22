import java.util.*;
 
public class MagicPowder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long k = sc.nextLong();
 
        long[] a = new long[n];
        long[] b = new long[n];
 
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
 
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextLong();
        }
 
        long lo = 0;
        long hi = 2000;
        long ans = 0;
 
        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;
            long need = 0;
 
            for (int i = 0; i < n; i++) {
                long diff = a[i] * mid - b[i];
 
                if (diff > 0) {
                    need += diff;
                }
            }
 
            if (need <= k) {
                ans = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        System.out.println(ans);
    }
}