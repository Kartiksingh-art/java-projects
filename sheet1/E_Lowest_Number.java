import java.util.Scanner;
public class E_Lowest_Number{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int min = Integer.MAX_VALUE;
        int Index = 0;
        for(int i =0;i<n;i++){
            int x = sc.nextInt();
            if(x<min){
                min = x;
                Index = i+1;

            }
            
        }
        System.out.print(min + " " + Index);
    
}
}
