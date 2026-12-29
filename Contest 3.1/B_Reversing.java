import java.util.Scanner;

public class B_Reversing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for(int i = 0;i<N;i++){
            arr[i] = sc.nextInt();
            for(int j =0; j<N;j++){
                if(arr[j]==0){
                    for(int x = 0;x<arr[j];x++){
                        System.out.println(arr[x]);
                    }
                }
            }
        }
    }
}
