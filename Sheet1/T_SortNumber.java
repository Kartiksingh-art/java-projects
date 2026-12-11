import java.util.Scanner;
public class T_SortNumber {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();   
        int c = sc.nextInt();
        if(a>b && a>c){
            if(b>c){
            System.out.println(c);
            System.out.println(b);
            System.out.println(a);
            } else if (c>b){
                System.out.println(b);
                System.out.println(c);
                System.out.println(a);
            }else {
                System.out.println(b);
                System.out.println(c);
                System.out.println(a);
            }
        } else if (b>a && b>c){
            if(a>c){
                System.out.println(c);
                System.out.println(a);
                System.out.println(b);
            } else if (c>a){
                System.out.println(a);
                System.out.println(c);
                System.out.println(b);
            }else {
                System.out.println(a);
                System.out.println(c);
                System.out.println(b);
            }
        } else if (c>a && c>b){
            if(a>b){
                System.out.println(b);
                System.out.println(a);
                System.out.println(c);
            } else if (b>a){
                System.out.println(a);
                System.out.println(b);
                System.out.println(c);
            }else {
                System.out.println(a);
                System.out.println(b);
                System.out.println(c);
            }
           
         } else if (a==b && a>c){
            System.out.println(c);
            System.out.println(a);
            System.out.println(b);
        } else if (a==c && a>b){
            System.out.println(b);
            System.out.println(a);
            System.out.println(c);
        } else if (b==c && b>a){
            System.out.println(a);
            System.out.println(b);
            System.out.println(c);
        } else if (a==b && a<c){
            System.out.println(a);
            System.out.println(b);
            System.out.println(c);
        } else if (a==c && a<b){
            System.out.println(a);
            System.out.println(c);
            System.out.println(b);
        } else if (b==c && b<a){
            System.out.println(b);
            System.out.println(c);
            System.out.println(a);
        } else if (a==b && a==c){
            System.out.println(a);
            System.out.println(b);
            System.out.println(c);
        } 


        System.out.println();
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
