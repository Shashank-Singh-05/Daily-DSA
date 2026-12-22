import java.util.*;
public class ATiredKnights {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        while(k-->0){
            int n = sc.nextInt();
            int ans = 0;
            for(int i=0;i<n;i++){
                int a = sc.nextInt();
                int fight;
                if( i == 0 || i == n-1){
                    fight = 1;
                }else fight = 2;
                ans = Math.max(ans, a-fight);
            }
            System.out.println(ans);
        }
    }
}