import java.util.Scanner;
public class A_Summation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Long[] a = new Long[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextLong();
        }
        Long sum =0l;
        for(int i=0;i<n;i++){
            sum += a[i];
        }
        System.out.println(Math.abs(sum));
        }
    }


