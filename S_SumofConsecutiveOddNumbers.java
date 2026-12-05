import java.util.Scanner;
public class S_SumofConsecutiveOddNumbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for(int i=0; i<T; i++){
            int x = sc.nextInt();
            int y = sc.nextInt();
            int start = 0, end = 0;
            if(x<y){
                start = x;
                end = y;
            }else{
                start = y;
                end = x;
            }
            int sum = 0;
            for(int j = start + 1 ; j <= end; j++){
                if(j%2 != 0){
                    sum += j;
                }
            }
            
            System.out.println(sum);

                
        }
    
}
}
