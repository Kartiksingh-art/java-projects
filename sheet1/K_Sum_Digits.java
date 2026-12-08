import java.util.Scanner;
public class K_Sum_Digits{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        String s = sc.next();
        long sum = 0;
        for(int i = 0;i<n;i++){
            sum = sum + s.charAt(i)-'0';
        }
        System.out.println(sum);

}
}
