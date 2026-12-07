import java.util.Scanner;

public class L_MaxSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for(int i =0;i<N;i++){
            int B = sc.nextInt();
            int[] arr = new int[B];
            arr[i] = sc.nextInt();
            System.out.println(arr);
        }
    }
}
