import java.util.Arrays;
import java.util.Scanner;

public class I_SmallestPair {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for(int i = 0;i<N;i++){
            int A = sc.nextInt();
            int[] arr= new int[A];
            for(int j = 0;j<A;j++){
                arr[j]=sc.nextInt();
            }
            long min = Integer.MAX_VALUE;
            for(int x = 1;x<N;x++){
                for(int y = x+1;y<N;y++){
                    long sum = (long) arr[x] + arr[y] + y - x;
                    min = Math.min(min, sum);
                }
            }
            System.out.print(min);
        }
}
}