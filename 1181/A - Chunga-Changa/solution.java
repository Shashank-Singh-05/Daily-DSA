import java.util.Scanner;
 
public class AChungaChanga {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
 
        long x = s.nextLong();
        long y = s.nextLong();
        long z = s.nextLong();
 
        long t = x + y;
        long m = t / z;
 
        long a = x % z;
        long b = y % z;
 
        long d = 0;
        if (a + b >= z) {
            long p = z - a;
            long q = z - b;
 
            if (p < q) {
                d = p;
            } else {
                d = q;
            }
        }
        System.out.println(m + " " + d);
        s.close();
    }
}