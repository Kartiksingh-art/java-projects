import java.util.Scanner;

public class Y_Rangesumquery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[] arr = new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }
        for(int j=0;j<M;j++){
            int X = sc.nextInt();
            int Y = sc.nextInt();
            int sum = 0;
            for(int x=X;x<Y+1;x++){
                sum += arr[x+1];
            }
            System.out.println(sum);
        }

    }
}
