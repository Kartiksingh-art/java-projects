import java.util.Scanner;
import java.util.Arrays;

public class Binarysearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {6,3,2,5,1,4};
        int x = 4;
        Arrays.sort(arr);
        int low = 0;
        int high = arr.length-1;
        while(low<=high){
            int mid = low +(high-low)/2;
            if(arr[mid]<x){
                high = high -1;
            }else if (arr[mid]>x){
                low = mid +1;
            }else if(arr[mid]==x){
                System.out.println("Yes");
            }
        }
        
    }
}
