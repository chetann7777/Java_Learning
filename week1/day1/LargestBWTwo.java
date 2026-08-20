import java.util.Scanner;
public class LargestBWTwo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the 1st number");
        double num1 = input.nextDouble();

        System.out.println("Enter the 2nd number");
        double num2 = input.nextDouble();

        if(num1 > num2){
            System.out.println("The largest number is " + num1);
        }
        else{
            System.out.println("The Largest number is " + num2);
        }
    }
}