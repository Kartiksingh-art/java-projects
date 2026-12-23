import java.util.Scanner;

public class C_compare{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String b = sc.nextLine();
        String c = sc.nextLine();
        if(b.compareTo(c)<=0){
            System.out.print(b);

        }else{
            System.out.print(c);

        }
        
    }
}
