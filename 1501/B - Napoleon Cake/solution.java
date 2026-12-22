import java.util.*;
public class BNapoleonCake {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            
            int cream = 0;
            for (int i = n - 1; i >= 0; i--) {
                cream = Math.max(cream, a[i]);
                a[i] = cream > 0 ? 1 : 0;
                if (cream > 0) cream--;
            }
            for (int x : a) sb.append(x).append(' ');
            sb.append('
');
        }
        System.out.print(sb);
    }
} 
 