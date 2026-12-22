import java.util.*;
public class BOrInMatrix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int m = s.nextInt(), n = s.nextInt();
        int[][] b = new int[m][n], a = new int[m][n];
 
        for(int i = 0; i < m; i++) {
            Arrays.fill(a[i], 1);
        }
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                b[i][j] = s.nextInt();
            }
        }
        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){
                if (b[i][j] == 0) {
                    for (int k = 0; k < n; k++) a[i][k] = 0;
                    for (int k = 0; k < m; k++) a[k][j] = 0;
                }
            }
        }
        for(int i= 0; i < m; i++){
            for(int j = 0; j<n; j++){
                int x = 0;
                for(int k = 0; k < n; k++) x |= a[i][k];
                for(int k = 0; k < m; k++) x |= a[k][j];
                if (x != b[i][j]) {
                    System.out.println("NO");
                    return;
                }
            }
        }
        System.out.println("YES");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) System.out.print(a[i][j] + " ");
            System.out.println();
        }    
    }
}