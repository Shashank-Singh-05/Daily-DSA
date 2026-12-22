import java.util.Scanner;
public class CTediousProblem {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
 
        while (t-- > 0) {
            int n = s.nextInt();
            long x = s.nextLong(), prev = 0;
            StringBuilder ans = new StringBuilder();
            boolean valid = true;
 
            for (int i = 0; i < n; i++) {
                long cur = s.nextLong();
                char opr = 0;
                long best = Long.MAX_VALUE;
 
                if (cur >= prev && cur < best) {
                    best = cur;
                    opr = '-';
                }
                if (cur + x >= prev && cur + x < best) {
                    best = cur + x;
                    opr = '+';
                }
                if (cur * x >= prev && cur * x < best) {
                    best = cur * x;
                    opr = '*';
                }
                if (best == Long.MAX_VALUE) {
                    valid = false;
                } else {
                    prev = best;
                }
 
                ans.append(opr);
            }
            System.out.println(valid ? ans : -1);
        }
    }
}