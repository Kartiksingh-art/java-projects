import java.util.Scanner;
public class Y_The_last_2_digits{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int ans = (a % 100)* (b%100);
        ans = (ans % 100) * (c % 100);
        ans = (ans % 100) * (d % 100);
        ans = ans % 100;
        System.out.printf("%02d",ans);
    }
}
