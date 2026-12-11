import java.util.Scanner;

public class rev_pattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 0; i<t;i++){
            String b = sc.next();
            if (b.contains("101") || b.contains("010")){
                System.out.println("Good");
            }else{
                System.out.println("Bad");
            }

        }
       
    }
}
