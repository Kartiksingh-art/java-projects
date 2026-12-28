import java.util.Scanner;

public class C_Traffic_Light {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            char c = sc.next().charAt(0);
            String s = sc.next();

            int nextGreen = -1;
            int max = 0;

            for (int i = 2 * n - 1; i >= 0; i--) {

                int index = i % n;

                if (s.charAt(index) == 'g') {
                    nextGreen = i;
                }

                if (i < n && s.charAt(index) == c) {
                    max = Math.max(max, nextGreen - i);
                }
            }

            System.out.println(max);
        }

        sc.close();
    }
}