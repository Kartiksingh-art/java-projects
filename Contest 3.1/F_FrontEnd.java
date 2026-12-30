import java.util.Scanner;

public class F_FrontEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int[] arr = new int[m]
        for(int i = 0;i<m;i++){
            int arr[i] = sc.nextInt();
            int s = 0;
            int j = n - 1;

            while (i <= j) {
                System.out.print(arr[i] + " ");
                i++;

                if (i <= j) {
                    System.out.print(arr[j] + " ");
                    j--;
                 }
            }
        }
    }
    
}
