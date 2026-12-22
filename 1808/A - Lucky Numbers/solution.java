import java.util.*;
public class ALuckyNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int t = sc.nextInt();
        while (t-- > 0) {
            int l = sc.nextInt(), r = sc.nextInt(), a = l, b = -1;
            for (int i = l; i <= r; i++) {
                int x = i, mx = 0, mn = 9;
                while (x > 0) {
                    int d = x % 10;
                    mx = Math.max(mx, d);
                    mn = Math.min(mn, d);
                    x /= 10;
                }
                if (mx - mn > b) { b = mx - mn; a = i; }
                if (b == 9) break;
            }
            sb.append(a).append('
');
        }
        System.out.print(sb);
    }
}