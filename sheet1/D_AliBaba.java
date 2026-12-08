import java.util.Scanner;

public class D_AliBaba {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        double d = sc.nextDouble();
        if(a+b+c==d){
            System.out.println("YES");
        }else if(a+b-c==d){
            System.out.println("YES");
        }else if(a+b*c==d){
            System.out.println("YES");
        }else if(a-b+c==d){
            System.out.println("YES");
        }else if(a-b-c==d){
            System.out.println("YES");
        }else if(a-b*c==d){
            System.out.println("YES");
        }else if(a*b-c==d){
            System.out.println("YES");
        }else if(a*b+c==d){
            System.out.println("YES");
        }else if(a*b*c==d){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
    
}
