package sheet2;
import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = sc.nextInt();
        int k = 1;
        for(int i = 0;i<=n;i++){
            for (int j = 1 ; j<=t;j++){
                k=k*j;
            }
        }System.out.println((k));
    }
}