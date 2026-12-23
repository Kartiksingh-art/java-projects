import java.util.Scanner;
import java.util.Arrays;

public class D_Fastsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int M = sc.nextInt();
        int[] arr = new int[M];
        int N = sc.nextInt();
        for(int i = 0;i<M;i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        for(int j =0;j<N;j++){
            int low = sc.nextInt();
            int high = sc.nextInt();
             // LOWER BOUND
        int lows = low;
        int highs = high;
        while (low<high) {
            int mid = low + (high-low)/2;
            if(arr[mid]>=low){
                high = mid;
            }else{
                low = mid+1;
            }
        }
        int lowerbound = low;
        System.out.println(lowerbound);

        // UPPER BOUND
        lows =low;
        highs= high ;
        while (low<high) {
            int mid = low + (high-low)/2;
            if(arr[mid]>high){
                high = mid;
            }else{
                low = mid+1;
            }
        }
        int upperbound = low;
        System.out.println(upperbound);
    }
        }
    }
