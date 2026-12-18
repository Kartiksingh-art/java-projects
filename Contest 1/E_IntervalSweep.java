import java.util.Scanner;

public class E_IntervalSweep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt();
        int R = sc.nextInt();
        if (L == 0 && R == 0) {
            System.out.println("YES");
        } else if (Math.abs(L - R) <= 1) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
        sc.close();
    }
}

