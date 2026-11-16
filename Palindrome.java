import java.util.Scanner;
public class Palindrome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        int[] arr= new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        boolean palindrone = true;
        for(int i=0;i<n/2;i++){
            if(arr[i] != arr[n-1-i]){
                palindrone = false;
                break;

            }
        }
        if(palindrone){
            System.out.print("YES");
        }else{
            System.out.print("NO");
        }


    }
}
