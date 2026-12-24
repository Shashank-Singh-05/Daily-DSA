import java.util.Scanner;
public class AFlippingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ones = 0, cur = 0, best = -1;
 
        while (n-- > 0) {
            int x = sc.nextInt();
            ones += x;
 
            int g;
            if(x == 0) g = 1 ;
            else g = -1;
            
            cur = Math.max(g, cur + g);
            best = Math.max(best, cur);
        }
 
        System.out.println(ones + best);
    }
}