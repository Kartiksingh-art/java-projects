import java.util.Scanner;

public class N_Check_Code {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        String C = sc.next();
        boolean flag = true;
        if(C.length() != A+B +1){
            flag = false;
        }else{
            if(C.charAt(A) != '-'){
                flag =false;
            }
            for(int i =0;i<C.length();i++){
                if(i==A){
                    continue;
                }
                if(C.charAt(i)<'0' || C.charAt(i)>'9'){
                    flag = false;
                    break;
                }
            }
        }
        if(flag){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
