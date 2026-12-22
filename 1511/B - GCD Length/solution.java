import java.util.*;
public class BGcdLength {
    static int p(int n) {
        return (int) Math.pow(10, n - 1);
    }
 
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int a = s.nextInt(), b = s.nextInt(), c = s.nextInt();
            System.out.println(p(a) + " " + (p(b) + p(c)));
        }
    }
}