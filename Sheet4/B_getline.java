import java.util.Scanner;

public class B_getline {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String b = sc.nextLine();
        System.out.println(b.substring(0,b.indexOf("\\")));
            }
        }