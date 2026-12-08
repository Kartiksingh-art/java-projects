import java.util.Scanner;

public class J_Lucky_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int min = Integer.MAX_VALUE;
        int count = 0;
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
            min = Math.min(min, arr[i]);
        }
        for(int j =0;j<n;j++){
            if(arr[j] == min){
                count++;
            
            }
        }
        if(count%2!=0){
            System.out.println("Lucky");
        }
        else{
            System.out.println("Unlucky");
        }

}
}