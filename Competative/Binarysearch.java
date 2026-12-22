import java.util.Scanner;
import java.util.Arrays;

public class Binarysearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int [] arr = new int[N];
        for(int i = 0;i<N;i++){
            arr[i] = sc.nextInt();
        }Arrays.sort(arr);
        for(int j =0;j<M;j++){
            int x = sc.nextInt();
            int low = 0;
            int high = arr.length-1;
            boolean ans = false;
            while(low <= high){
                int mid = low +(high-low)/2;
                if(arr[mid]==x){
                    ans = true;
                    break;
                }else if (arr[mid]>x){
                    high = mid -1;
                }else if(arr[mid]<x){
                    low = mid +1;
                    
                }
            }
            if(ans){
               System.out.println("Yes");
            }else{
                System.out.println("No");
            }         
    }
}
}