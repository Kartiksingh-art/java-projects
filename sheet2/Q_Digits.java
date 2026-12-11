import java.util.Scanner;

public class Q_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long lastdigit=0;
        for(int i =0;i<a;i++){
            long b = sc.nextLong();
            while(b>0){
            lastdigit=b%10;
            System.out.print(lastdigit + " ");
            b = b/10;
        }System.out.println();
    }
}
}
