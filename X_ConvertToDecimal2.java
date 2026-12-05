import java.util.Scanner;

public class X_ConvertToDecimal2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for (int i = 0; i < N; i++) {
            int B = sc.nextInt();
            int count = 0;
            while (B > 0) {
                if (B % 2 == 1) {
                    count++;
                }
                B /= 2;
            }
            double ans = Math.pow(2, count) -1;
            int C = 0;
            ans=C;
            System.out.println(C);
        }
        sc.close();
    }
}
