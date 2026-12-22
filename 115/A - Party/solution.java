import java.util.*;
public class AParty {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] p = new int[n + 1];
 
        for (int i = 1; i <= n; i++) {
            p[i] = sc.nextInt();
        }
 
        int ans = 0;
        for (int i = 1; i <= n; i++) {
            int d = 0, cur = i;
            while (cur != -1) {
                d++;
                cur = p[cur];
            }
            ans = Math.max(ans, d);
        }
        System.out.println(ans);
    }
}