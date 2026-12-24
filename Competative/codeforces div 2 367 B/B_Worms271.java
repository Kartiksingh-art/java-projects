import java.util.Arrays;
import java.util.Scanner;

public class B_Worms271 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for(int i =0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int B = arr.length;
        int [] ss = new int[B];
        for(int d =0;d<B;d++){
            for(int f =1;f<B;f++){
                ss[d] = arr[d] + arr[f -1];
            }
        }
        int M = sc.nextInt();
        for(int j =0;j<M;j++){
            int x = sc.nextInt();
            // UPPER BOUND
            int low =0;
            int high = arr.length;
            while (low<high) {
                int mid = low + (high-low)/2;
                if(ss[mid]>=x){
                    high = mid;
                }else{
                    low = mid+1;
                }
            }
            int lowerbound = low;
            System.out.println(lowerbound);
    }
}
}