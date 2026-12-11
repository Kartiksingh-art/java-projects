import java.util.Arrays;
import java.util.Scanner;

public class Z_BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        long M = sc.nextLong();
        int[] arr = new int[N];
        for(int i = 0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        for(int j = 0; j < M; j++){
            long X = sc.nextLong();
            int left = 0;
            int right = N - 1;
            boolean found = false;
             while (left <= right) {
                int mid = left + (right - left) / 2;
                if (arr[mid] == X) {
                    found = true;
                    break;
                } else if (arr[mid] < X) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

        if(found){
            System.out.println("found");
        }else{
            System.out.println("not found");
           }
        }
    }
}
