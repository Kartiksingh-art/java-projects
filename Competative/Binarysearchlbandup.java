import java.util.Arrays;
import java.util.Scanner;

public class Binarysearchlbandup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] N = {1,3,5,5,5,7,9};  
        int M = 5;        
        // LOWER BOUND
        int low =0;
        int high = N.length;
        while (low<high) {
            int mid = low + (high-low)/2;
            if(N[mid]>=M){
                high = mid;
            }else{
                low = mid+1;
            }
        }
        int lowerbound = low;
        System.out.println(lowerbound);

        // UPPER BOUND
        low =0;
        high = N.length;
        while (low<high) {
            int mid = low + (high-low)/2;
            if(N[mid]>M){
                high = mid;
            }else{
                low = mid+1;
            }
        }
        int upperbound = low;
        System.out.println(upperbound);
    }
}
