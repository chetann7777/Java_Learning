import java.util.Scanner;
public class SimpleInterest{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Principal Amount");
        double principal = sc.nextDouble();
        System.out.println("Enter the rate of Interest");
        double rate = sc.nextDouble();
        System.out.println("Enter the time in years");
        double time = sc.nextDouble();

        double interest = (principal * rate * time) / 100;
        System.out.println("Interest Amount = " + interest);
    }
}