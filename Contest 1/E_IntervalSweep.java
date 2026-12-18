import java.util.Scanner;

public class E_IntervalSweep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt();
        int R = sc.nextInt();
        if(R==0|| L==0){
            System.out.println("NO");
        }
        if(L%2 ==0 || R%2 ==0){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}

