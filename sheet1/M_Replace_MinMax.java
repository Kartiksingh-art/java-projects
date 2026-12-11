import java.util.Scanner;

public class M_Replace_MinMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for(int i = 0;i<N;i++){
            arr[i] = sc.nextInt();}
            for(int j=0;j<N;j++){
            int C = Math.max(arr[j]);
            int B = Math.min(arr[j]);
            int temp =0;
            C = temp;
            B = C;
        }System.out.println(C,B);
        
    }
}
