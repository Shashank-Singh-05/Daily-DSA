import java.util.Scanner;
public class AKeysAndLockers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        
        while(t-- > 0){
            int n = s.nextInt(), b = 16;
            while(n-- >0){
                int a = s.nextInt();
                if( a % 3 != 2 && a<b) b = a;    
            }
            System.out.println(b == 16? -1 : b );
        }
        
    }
}