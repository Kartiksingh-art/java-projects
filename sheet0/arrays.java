import java.util.Scanner;
public class arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[]a = {10,20,30,40,50};
        System.out.println(a[0]);
        System.out.println(a.length);
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]+ " ");
        }
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[]b = new int[n];
        for(int i=0;i<n;i++){
            b[i] = sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.println(b[i]+ " ");
        }
    }
}