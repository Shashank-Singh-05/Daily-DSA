import java.util.*;
public class BBananaBoxes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            Map<Integer, Integer> m = new HashMap<>();
 
            for (int i = 1; i <= n; i++) {
                m.put(sc.nextInt(), i);
            }
 
            long dist = 0;
            int cur = 1;
 
            for (int x = n; x >= 1; x--) {
                dist += Math.abs(cur - m.get(x));
                cur = m.get(x);
            }
            System.out.println(dist);
        }
    }
}