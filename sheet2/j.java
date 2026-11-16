package sheet2;
import java.util.Scanner;;
public class j {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean prime = true;
        int i =2;
        for (;i<=n;i++){
            for(int j=2; j<i; j++){
                if(i%j==0){
                    prime=false;
                    break;
                }
            }
        }if(prime){
            System.out.println(i + "");
        }
    }
    
}
