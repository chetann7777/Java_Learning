import java.util.Scanner;
public class EvenOdd{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Number");
        int num = input.nextInt();
        if(num % 2 == 0){
            System.out.println("This number is Even");
        }
        else{
            System.out.println("This number is Odd");
        
        }
        input.close();
    }
}