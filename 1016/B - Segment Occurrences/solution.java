import java.util.*;
public class BSegmentOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
 
        int n = sc.nextInt();
        int m = sc.nextInt();
        int q = sc.nextInt();
 
        String s = sc.next();
        String t = sc.next();
 
        int[] p = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int match = s.startsWith(t, i - 1) ? 1 : 0;
            p[i] = p[i - 1] + match;
        }
        while (q-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();
 
            int e = r - m + 1; // last valid starting index for t to fit completely within s[l..r]
            if (e < l) {
                sb.append(0).append('
');
            } else {
                sb.append(p[e] - p[l - 1]).append('
');
            }
        }
 
        System.out.print(sb);
    }
}