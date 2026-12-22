import java.util.Scanner;

public class G_Katryoshka {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long k = Math.min(c,Math.min(a, (a+b)/2));
        System.out.println(k);

    }
}
