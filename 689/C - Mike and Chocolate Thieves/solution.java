import java.util.*;
public class CMikeAndChocolateThieves {
 
    static long count(long n){
        long res = 0;
        for(long k = 2; k*k*k <=n; k++){
            res += n/(k*k*k);
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long m = sc.nextLong();
 
        long l = 0, r  = 10000000000000000L;
        long ans = -1;
 
        while (l <= r) {
            long mid = (l + ( r - l ) / 2);
            long c = count(mid);
            if (c >= m) {
                if(c == m) ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        System.out.println(ans);
    }
}