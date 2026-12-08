import java.util.Scanner;
public class W_MathematicalExpression {
    public static void main(String[] agrs){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        char s = sc.next().charAt(0);
        int b = sc.nextInt();
        char c = sc.next().charAt(0);
        long d = sc.nextLong();
        
        if(s == '+'){
            if(a+b==d){
                System.out.println("Yes");
            }
            else{
                System.out.println(a+b);
            }
        }
        else if(s == '-'){
            if(a-b==d){
                System.out.println("Yes");
            }
            else{
                System.out.println(a-b);
            }
        }
        else if(s == '*'){
            if(a*b==d){
                System.out.println("Yes");
            }
            else{
                System.out.println(a*b);
            }
        }
    }
  }
    

