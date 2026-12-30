
import java.util.Scanner;

public class F_FrontEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int[] arr = new int[m];

        // Step 1: Input
        for (int i = 0; i < m; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 2: Two pointers
        int s = 0;
        int j = arr.length - 1;

        while (s <= j) {
            System.out.print(arr[s] + " ");
            s++;

            if (s <= j) {
                System.out.print(arr[j] + " ");
                j--;
            }
        }
    }
}
