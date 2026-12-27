import java.util.*;
public class BNonCoprimePartition {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        if (n <= 2) {
            System.out.println("No");
            return;
        }
        int k = (n + 1) / 2;
        StringBuilder sb = new StringBuilder();
        sb.append("Yes
1 ").append(k).append("
").append(n - 1);
        for (int i = 1; i <= n; i++) {
            if (i != k) sb.append(" ").append(i);
        }
        System.out.println(sb);
    }
}