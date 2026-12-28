import java.util.Arrays;
import java.util.Scanner;

public class A_K_divisible_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
       for(int i = 0 ; i< m ; i++){
            int n = sc.nextInt();
            int[] a = new int[n];
            int k = sc.nextInt();
            for(int j = 0 ; j<n ; j++){
                a[j] = sc.nextInt();
                
            }  Arrays.sort(a);
        int x = sc.nextInt();
        
        int low = 0;
       int high = a.length;
       while(low<high){
        int mid = low + (high-low)/2;
        if(a[mid] > x){
            high = mid;
        }else{
            low = mid + 1;
        }
       }
       int upperbound = low;
           System.out.println(upperbound); 
    }

        }
    }