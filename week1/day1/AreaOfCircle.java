import java.util.Scanner;
public class AreaOfCircle{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the radius of Circle");
        double radius = input.nextDouble();
        double Area = 3.14 * radius * radius;
        System.out.println("Area Of Circle = " + Area);
    }
}