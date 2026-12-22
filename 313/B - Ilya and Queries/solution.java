import java.util.*;
 
public class BIlyaAndQueries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n = s.length();
 
        int[] cnt = new int[n];
        for (int i = 1; i < n; i++) {
            cnt[i] = cnt[i - 1];
            if (s.charAt(i) == s.charAt(i - 1)) {
                cnt[i]++;
            }
        }
 
        int m = sc.nextInt();
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < m; i++) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            ans.append(cnt[r - 1] - cnt[l - 1]).append('
');
        }
        System.out.print(ans);
        sc.close();
    }
}