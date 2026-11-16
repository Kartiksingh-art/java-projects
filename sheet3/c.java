import java.util.Scanner;
public class c {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i =0;i<n;i++){
            int x = sc.nextInt();
            if(x>0){
                x = 1;
            }else if(x<0){
                x = 2;
            }
            System.out.print(x);
            if(i<n-1){
                System.out.print(" ");
            }
        }
    }

    
}
