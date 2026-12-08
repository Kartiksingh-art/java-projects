
import java.util.Scanner;

public class I_Smallest_Pair {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int j = 0; j < n; j++) {
                arr[j] = sc.nextInt();
            }

            int ans = Integer.MAX_VALUE;

            for (int x = 0; x < n; x++) {
                for (int y = x + 1; y < n; y++) {
                    ans = Math.min(ans, arr[x] + arr[y] + y - x);
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
