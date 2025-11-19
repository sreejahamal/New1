import java.util.Scanner;

/**
 * Write a description of class q4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q4
{
    public static void main(String[] args){
        Scanner name=new Scanner(System.in);
        System.out.println("Enter student name:");
        String Studentname=name.nextLine();
        System.out.println(Studentname);
        System.out.println("Enter student age:");
        int Studentage=name.nextInt();
        System.out.println(Studentage);
        System.out.println("Enter student GPA:");
        double StudentGPA=name.nextDouble();
        System.out.println(StudentGPA);
        
    }
}