package sheet2;
import java.util.Scanner;
public class I_Palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int original = n;
        int reverse = 0;
        while(n>0){
            int digit = n%10;
            reverse = reverse * 10 +digit;
            n = n/10;
        }
        if(original == reverse){
            System.out.println(reverse);
            System.out.println("YES");
        }
        else{
            System.out.println(reverse);
            System.out.println("NO");
        }
    }
    
}
