import java.util.Arrays;
import java.util.Scanner;

public class A_K_divisible_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        for(int i = 0 ; i< m ; i++){
           int n = sc.nextInt();
           int K = sc.nextInt();
           for(int j=0;j<K;j++){
            int mid = j*n;
            if(mid%K==0){
                System.out.println(j);
            }

           }
       }
    }
    }