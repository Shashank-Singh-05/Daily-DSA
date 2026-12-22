import java.util.Scanner;
public class ACapsLock {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        
        boolean isCAP = true;
        for (int i = 1; i < s.length(); i++) {
            if (Character.isLowerCase(s.charAt(i))) {
                isCAP = false;
                break;
            }
        }
        if(isCAP){
            for(int i = 0; i<s.length(); i++){
                if(Character.isLowerCase(s.charAt(i))){
                    System.out.print(Character.toUpperCase(s.charAt(i)));
                } else {
                    System.out.print(Character.toLowerCase(s.charAt(i)));
                }
            }
        }else{
            System.out.print(s);
        }
    }
}