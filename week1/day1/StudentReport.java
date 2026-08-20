import java.util.Scanner;
public class StudentReport{
    public static void main(String[] args){
        System.out.println("Day-1 of learning Java.");

    Scanner input = new Scanner(System.in);
    System.out.println("Enter your Name");
    String Name = input.nextLine();
    System.out.println("Enter your age");
    int age = input.nextInt();
    System.out.println("Enter your DSA Marks");
    int DSA = input.nextInt();
    System.out.println("Enter your Java Marks");
    int Java = input.nextInt();
    System.out.println("Enter your DBMS Marks");
    int DBMS = input.nextInt();

    System.out.println("Name of Student is " + Name);
    System.out.println("Age of Student is " + age);
    
    int Total = DSA + Java + DBMS;
    System.out.println("Total Marks are " + Total);

    double Average = Total / 3.0;
    System.out.println("Average Marks is " + Average);

    double Percentage = (Total / 300.0) * 100;
    System.out.println("Percentage obtained are " + Percentage);




    

    }
}