import java.util.Scanner;
public class H_datatype {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       long n = sc.nextLong();
       long k = sc.nextLong();
       long a = sc.nextLong();
        if((n*k)%a != 0){
            System.out.println("double");
        }
        else if((n*k)/a <= Integer.MAX_VALUE){
            System.out.println("int");
        }
        else{
            System.out.println("long long");
        }
       
        
    }
}
