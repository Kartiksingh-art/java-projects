import java.util.Scanner;

public class subarray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
    
        }
        int count =0;
        boolean alleven = true;
        for(int i = 0;i<n;i++){
            if(arr[i]%2!=0){
                alleven = false;
                break;
            }
        }
        if(!alleven){
            break;
        }
        for(int i =0;i<n;i++){
            arr[i]/=2;
        }
        count++;
    }
    System.out.println(count);
}
