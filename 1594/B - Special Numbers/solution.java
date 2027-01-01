import java.util.*;
public class BSpecialNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        long mod = 1_000_000_007;
 
        while (t-- > 0) {
            long n = sc.nextLong();
            long k = sc.nextLong();
            long ans = 0;
            long power = 1;
 
            while (k > 0) {
                if ((k & 1) == 1) {
                    ans = (ans + power) % mod;
                }
                power = (power * n) % mod;
                k >>= 1;
            }
            System.out.println(ans);
        }
    }
}