import java.util.*;
public class DBigJumps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextInt();
            String s = sc.next();
            long ans = 0;
            long cnt = 1;
            for (int i = 1; i < n; i++) {
                char x = s.charAt(i), p = s.charAt(i - 1);
                if ((x == 'L' || x == 'R') == (p == 'L' || p == 'R')) {
                    if (x != p){
                        ans += cnt;
                    }
                    cnt++;
                } else {
                    cnt = 1;
                }
            }
            System.out.println(ans);
        }
    }
}