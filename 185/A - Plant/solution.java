import java.math.BigInteger;
import java.util.*;
public class APlant {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        BigInteger n = s.nextBigInteger();
        BigInteger m = BigInteger.valueOf(1000000007);
        BigInteger t = BigInteger.TWO;
 
        BigInteger a = t.modPow(n, m);
        BigInteger b = a.multiply(a.add(BigInteger.ONE)).mod(m);
        BigInteger ans = b.multiply(t.modInverse(m)).mod(m);
        
        System.out.println(ans);
    }
}