import java.util.Scanner;
public class A_K {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        int t = sc.nextInt();
        for(int i =0;i<t;i++){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int low = 0;
            int high= n ;
            while (low<high) {
                int mid = low + (high-low)/2;
                if(arr[mid]>high){
                    high = mid;
                }else{
                    low = mid+1;
                }
        }
            int upperbound = low;
            System.out.println(upperbound);

        }


        }

    }