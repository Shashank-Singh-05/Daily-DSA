import java.util.*;
public class QAQ{
    public static void main(String[] args) {
        String s = new Scanner(System.in).next();
        int qb = 0, a = 0, qf = 0;
        for(char c : s.toCharArray()){
            if(c == 'Q'){
                qb++;
                qf += a;
            }else if(c == 'A'){
                a += qb;
            }
        }System.out.println(qf);
    }
}