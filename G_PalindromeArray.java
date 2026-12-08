import java.util.Scanner;

public class G_PalindromeArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0; i<n;i++){
            arr[i] = sc.nextInt();
        }
         boolean p = true;
         for(int i =0;i<n/2;i++){
             if(arr[i]!=arr[n-i-1]){
                p = false;
                break;
            }
        }
        if(p){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
}
}
