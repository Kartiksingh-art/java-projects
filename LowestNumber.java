import java.util.Scanner;

public class LowestNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0; i<n;i++){
            arr[i] = sc.nextInt();
        }
        int min = Integer.MAX_VALUE;
        int position = 0;
        for(int i = 0; i<n;i++){
            int x = sc.nextInt();
            if(x<min){
                min = x;
                position = i;

            }
        }
        System.out.println(min+ " "+position);
    
}
}
 //for(int i=n-1;i>=0;i++){
  //  System.out.println();
 //}

 // boolen p = true;
 //for(int i =0;i<n/2;i++){
   // if(arr[i]!=arr[n-i-1]){
   //     p = false;
    //    break;
    //}
 //}
 //if(p){
   // System.out.println("YES");
 //}else{
   // System.out.println("NO");
 //}