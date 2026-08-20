import java.util.Scanner;
public class SwappingNumbers{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the 1st number");
        int n1 = input.nextInt();

        System.out.println("Enter the 2nd Number");
        int n2 = input.nextInt();

         System.out.println("Numbers Before Swapping " + n1 + " and " + n2);


        int temp = n1;
        n1 = n2;
        n2 = temp;
      System.out.println("Numbers after Swapping = " + n1 + " and " + n2);
            input.close();
    }
}