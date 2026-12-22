import java.util.*;
public class CPowersOfTwo {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        long n = s.nextInt();
        int k = s.nextInt();
        long[] x = new long[k];
 
        if( k>n || k < Long.bitCount(n)){
            System.out.println("NO");
            return;
        }
        Arrays.fill(x, 1);
        long add = k;
        for(int i = 0; i<k; i++){
            while(add + x[i] <= n){
                add += x[i];
                x[i] *= 2;
            }
        }
        System.out.println("YES");
        StringBuilder ans = new StringBuilder();
        for(long j : x ) ans.append(j).append(" ");
        System.out.println(ans);
        s.close();
    }
}