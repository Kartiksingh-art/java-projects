import java.util.Scanner;

public class N_NumbersHistogram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int b = sc.nextInt();
        for(int i =0;i<b;i++){
            int v = sc.nextInt();
            for(int j = 0 ; j<v;j++){
                System.out.print(s);
            }System.out.println();
        }
    }
}
