import java.util.Scanner;

public class V_FrequencyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[] arr = new int[N];
        for(int i =0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        int[] freq = new int[M + 1];
        for (int i = 0; i < N; i++) {
            freq[arr[i]]++;
        }
        for (int i = 1; i <= M; i++) {
            System.out.println(freq[i]);
        }
    }
}

