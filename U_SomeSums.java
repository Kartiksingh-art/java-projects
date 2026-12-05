import java.util.Scanner;

public class U_SomeSums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int A = sc.nextInt();
        int B = sc.nextInt();
        int ans =0;
        for(int i = 1 ; i<=20;i++){
            int temp = i;
            int sum = 0;
            while(temp > 0) {
                sum += temp % 10;
                temp = temp / 10;
            }if(sum>=A && sum<=B){
                sum+=i;
            }
        }System.out.println(ans);
    }
}
