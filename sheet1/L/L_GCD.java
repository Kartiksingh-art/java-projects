import java.util.Scanner;
public class L_GCD {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int limit = Math.min(a,b);
        int gcd = 1;
        for(int i=1;i<=limit;i++){
            if(a%i==0 && b%i==0){
                gcd = i;
            }
        }
                    System.out.println(gcd);
    }
}
