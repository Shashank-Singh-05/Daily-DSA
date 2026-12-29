import java.util.*;
public class BEatingContest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();
 
            if (x == 1 || x == n || y == 1 || y == m || n % 2 == 0 || m % 2 == 0) {
                System.out.println("Alice");
            } else {
                System.out.println("Bob");
            }
        }
    }
}