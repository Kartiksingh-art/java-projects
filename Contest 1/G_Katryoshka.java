import java.util.Scanner;

public class G_Katryoshka {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int k = Math.min(c,Math.min(a, (a+b)/2));
        System.out.println(k);

    }
}
