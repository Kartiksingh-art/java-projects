import java.util.Scanner;

public class R_SequenceofNumbersandSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            int N = sc.nextInt();
            int M = sc.nextInt();
            if (N<=0 || M<=0) {
                break;
            }else{
                int max = Math.max(N, M);
                int min = Math.min(N, M);
                int sum = 0;
                for (int i = min; i <= max; i++) {
                    sum += i;
                    System.out.print(i + " ");

                }
                System.out.println("sum =" + sum);
            }
            }
        }
    }
    

