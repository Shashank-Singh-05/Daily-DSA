import java.io.*;
import java.util.*;
 
public class CBetweenNeighbors {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
 
        int t = Integer.parseInt(st.nextToken());
 
        while (t-- > 0) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int q = Integer.parseInt(st.nextToken());
 
            int s = 1;
            while (s < n) {
                s *= 2;
            }
 
            int[] mn = new int[2 * s];
            int[] mx = new int[2 * s];
            Arrays.fill(mn, Integer.MAX_VALUE);
            Arrays.fill(mx, Integer.MIN_VALUE);
 
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                int v = Integer.parseInt(st.nextToken());
                mn[s + i] = v;
                mx[s + i] = v;
            }
 
            for (int i = s - 1; i >= 1; i--) {
                mn[i] = Math.min(mn[2 * i], mn[2 * i + 1]);
                mx[i] = Math.max(mx[2 * i], mx[2 * i + 1]);
            }
 
            while (q-- > 0) {
                st = new StringTokenizer(br.readLine());
                int tp = Integer.parseInt(st.nextToken());
 
                if (tp == 1) {
                    int p = Integer.parseInt(st.nextToken());
                    int v = Integer.parseInt(st.nextToken());
 
                    int id = s + p - 1;
                    mn[id] = v;
                    mx[id] = v;
 
                    id /= 2;
                    while (id >= 1) {
                        mn[id] = Math.min(mn[2 * id], mn[2 * id + 1]);
                        mx[id] = Math.max(mx[2 * id], mx[2 * id + 1]);
                        id /= 2;
                    }
                } else {
                    int x = Integer.parseInt(st.nextToken());
 
                    if (x < mn[1] || x > mx[1]) {
                        out.println(-1);
                    } else {
                        int u = 1;
                        int l = 0;
                        int r = s - 1;
 
                        while (u < s) {
                            int m = (l + r) / 2;
                            int lc = 2 * u;
                            int rc = 2 * u + 1;
 
                            if (mn[lc] <= x && x <= mx[lc]) {
                                u = lc;
                                r = m;
                            } else if (mn[rc] <= x && x <= mx[rc]) {
                                u = rc;
                                l = m + 1;
                            } else {
                                l = m;
                                break;
                            }
                        }
 
                        int a = l + 1;
                        if (a == n) {
                            a = n - 1;
                        }
                        out.println(a);
                    }
                }
            }
        }
 
        out.flush();
    }
}