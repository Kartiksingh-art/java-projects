import java.util.Scanner;

public class F_Reversing {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] arr = new long[n];
        for(int i =0; i<n;i++){
            arr[i] = sc.nextInt();
        }
        for(int j=n-1;j>0 ;j--){
            System.out.println(arr[j]+" ");
        }
        }
}
