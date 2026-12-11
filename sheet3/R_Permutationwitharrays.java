
import java.util.Arrays;
import java.util.Scanner;

public class R_Permutationwitharrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {
            int n = sc.nextInt();

            int[] arr = new int[n];
            int[] s = new int[n];

            for (int j = 0; j < n; j++) {
                arr[j] = sc.nextInt();
            }

            for (int j = 0; j < n; j++) {
                s[j] = sc.nextInt();
            }

            Arrays.sort(arr);
            Arrays.sort(s);

            if (Arrays.equals(arr, s)) {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }

        sc.close();
    }
}
