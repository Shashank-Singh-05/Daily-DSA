import java.io.*;
import java.util.*;
public class EOneStepShuffle {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        int t = Integer.parseInt(br.readLine().trim());
 
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            long[] a = new long[n];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) a[i] = Long.parseLong(st.nextToken());
 
            long[] stay = new long[n];
            long[] swap = new long[n];
            stay[0] = 0;
            stay[1] = swap[1] = Math.abs(a[0] - a[1]);
 
            for (int i = 2; i < n; i++) {
                stay[i] = Math.min(
                    stay[i - 1] + Math.abs(a[i - 1] - a[i]),
                    swap[i - 1] + Math.abs(a[i - 2] - a[i])
                );
 
                long prev = stay[i - 2] + Math.abs(a[i - 2] - a[i]);
                if (i >= 3)
                    prev = Math.min(prev, swap[i - 2] + Math.abs(a[i - 3] - a[i]));
                swap[i] = prev + Math.abs(a[i] - a[i - 1]);
            }
            out.println(Math.min(stay[n - 1], swap[n - 1]));
        }
        out.flush();
    }
}