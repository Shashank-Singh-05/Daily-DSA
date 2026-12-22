import java.util.*;
public class BTwoButtons {
    public static void main(String[] a) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int m = s.nextInt();
        int c = 0;
        while (m > n) {
            m = m % 2 == 0 ? m / 2 : m + 1;
            c++;
        }
        System.out.println(c + n - m);
    }
}