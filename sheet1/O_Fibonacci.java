import java.util.Scanner;

public class O_Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long first = 0;
        long second = 1;
        if(n==1){
            System.out.println(0);
        }else if(n==2){
            System.out.println(1);
        }else{
            long ans =0;
            for(int i=3;i<=n;i++){
                ans = first + second;
                first = second;
                second = ans;
            }
            System.out.println(second);
        }
    }
}
