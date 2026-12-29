
import java.util.Scanner;

public class B_Reversing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        int lastZero = -1;

        for (int i = 0; i < N; i++) {
            if (arr[i] == 0) {
                lastZero = i;
            }
        }

        for (int i = lastZero - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        for (int i = lastZero; i < N; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
