import java.util.Scanner;
public class I_Lucky_Numbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int a = s.charAt(0)-'0';
        int b = s.charAt(1)- '0';
        if(a!=0 && b%a == 0 || b!=0 && a%b == 0){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }

    }
}

