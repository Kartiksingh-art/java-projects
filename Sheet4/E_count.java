import java.util.Scanner;
public class E_count {
      public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int sum = 0;
        for(int i = 0;i<str.length();i++){
            int digit = str.charAt(i) - '0';
            sum = sum + digit;

        }
        System.out.println(sum);
    
}
}