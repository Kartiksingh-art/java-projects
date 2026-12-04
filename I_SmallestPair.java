import java.util.Arrays;
import java.util.Scanner;

public class I_SmallestPair {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i =0;i<t;i++){
            int n  = sc.nextInt();
            int[] arr= new int[n];
            for(int j = 0;j<n;j++){
                arr[i] = sc.nextInt();
        }
            long min = Integer.MAX_VALUE;
            for(int x = 1;x<t;x++){
                for(int y = x+1;y< t;y++){
                    long sum = (long) arr[x] + arr[y] + y - x;
                    min = Math.min(min, sum);
                }
            }
            System.out.print(min);
        }
}
}
