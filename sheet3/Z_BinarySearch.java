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
            boolean found = false;
            for(int x = 0; x < N; x++){
                if(arr[x] == X){
                    found = true;
                    break;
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
