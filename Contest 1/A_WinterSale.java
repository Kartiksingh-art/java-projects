
import java.util.Scanner;

public class A_WinterSale {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int X = sc.nextInt();
        int P = sc.nextInt();

        double F = (P * 100.0) / (100 - X);

        System.out.println(F);

        sc.close();
    }
}
