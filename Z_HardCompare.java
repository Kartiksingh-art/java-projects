import java.util.Scanner;
public class z {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d = sc.nextDouble();
        double e = b * Math.log(a);
        double f = c * Math.log(d);
        if(e>f){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}
