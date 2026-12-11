import java.util.Scanner;

public class M_Replace_MinMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        int minIndex = 0;
        int maxIndex = 0;

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] < arr[minIndex]) {
                minIndex = i;
            }

            if (arr[i] > arr[maxIndex]) {
                maxIndex = i;
            }
        }

        int temp = arr[minIndex];
        arr[minIndex] = arr[maxIndex];
        arr[maxIndex] = temp;

        for (int i = 0; i < N; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
