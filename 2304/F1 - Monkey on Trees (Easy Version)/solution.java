import java.io.*;
import java.util.*;
public class F1MonkeyOnTreesEasyVersion {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        int t = Integer.parseInt(br.readLine().trim());
 
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            long start = 0, cur = 0, last = 0;
 
            for (int i = 0; i < n; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                long a = Long.parseLong(st.nextToken()) + Long.parseLong(st.nextToken());
                if (i == 0)
                    start = cur = a;
                else if (a == cur + 1)
                    cur++;
                last = a;
            }
            if (cur >= last)
                out.println(Math.max(0, last - start));
            else
                out.println(-1);
        }
        out.flush();
    }
}