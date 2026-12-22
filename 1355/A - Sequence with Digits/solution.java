import java.util.*;
public class ASequenceWithDigits {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            long a = s.nextLong(); 
            long k = s.nextLong(); 
            
            while (k-- > 1) {
                long max = 0;
                long min = 9;
                long temp = a;
                
                while (temp > 0) {
                    long digit = temp % 10;
                    max = Math.max(max, digit);
                    min = Math.min(min, digit);
                    temp /= 10;
                }               
                if (min == 0) {
                    break; 
                }                
                a += max * min;
            }
            System.out.println(a);
        }
    }
}