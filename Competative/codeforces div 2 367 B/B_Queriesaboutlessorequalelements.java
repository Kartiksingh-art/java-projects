import java.util.Arrays;
import java.util.Scanner;

public class B_Queriesaboutlessorequalelements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[] arr = new int[m];
        for(int i =0;i<m;i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        for(int j =0;j<n;j++){
            int x = sc.nextInt();
            int low = 0;
            int high = arr.length;
            while (low<high) {
                int mid = low + (high - low)/2;
                if(arr[mid]>x){
                    high = mid;
                }else{
                    low = mid +1;
                }       
            }
            int upperbound = low;
            System.out.println(upperbound);
        }
    }
}
