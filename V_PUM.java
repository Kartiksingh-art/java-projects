import java.util.Scanner;

public class V_PUM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int count = 1;
        for(int i = 0;i<N;i++){
            
            System.out.print(count + " ");
            count++;
            System.out.print(count + " ");
            count++;
            System.out.print(count + " ");
            count++;
            System.out.println("PUM");
            count++;
        }

        }
    }

