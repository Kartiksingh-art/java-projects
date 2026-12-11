import java.util.Scanner;
public class R_Age_in_Days {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Days = sc.nextInt();
        int Years = Days/365;
        int RemainingDays = Days%365;
        int Months = RemainingDays/30;
        int days = RemainingDays%30;
        System.out.println(Years + " years");
        System.out.println(Months + " months");
        System.out.println(days + " days");
    }
}
