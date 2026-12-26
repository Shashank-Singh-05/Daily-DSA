import java.util.*;
 
public class BFishLoveBottle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            long n = sc.nextLong();
            long m = sc.nextLong();
            long l1 = sc.nextLong();
            long r1 = sc.nextLong();
            long l2 = sc.nextLong();
            long r2 = sc.nextLong();
 
            boolean fihh = false;
            boolean meow = false;
 
            if (n <= l1) {
                meow = true;
            } else {
                n = n - l1 - 1;
                m = m + l1;
 
                if (m <= l2) {
                    fihh = true;
                } else if (l2 > l1) {
                    fihh = true;
                } else if (l1 > l2) {
                    meow = true;
                } else if (n >= m - l2) {
                    fihh = true;
                } else {
                    meow = true;
                }
            }
            if (fihh) {
                System.out.println("Fish");
            } else if (meow) {
                System.out.println("Cat");
            }
        }
    }
}