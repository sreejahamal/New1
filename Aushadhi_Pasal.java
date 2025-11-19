import java.util.Scanner;

/**
 * Write a description of class Aushadhi_Pasal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Aushadhi_Pasal
{
    public static void main(String [] args){

        Scanner value=new Scanner(System.in);
        System.out.println("Enter medicine name: ");
        String medName=value.nextLine();
        System.out.println();
        System.out.println("Enter medicine price: ");
        double medPrice=value.nextDouble();
        System.out.println();
        System.out.println("Enter number of medicines available: ");
        int medAmount=value.nextInt();
        value.nextLine();
        System.out.println();
        
        System.out.println("Enter medicine name: ");
        String medName2=value.nextLine();
        System.out.println();
        System.out.println("Enter medicine price: ");
        double medPrice2=value.nextDouble();
        System.out.println();
        System.out.println("Enter number of medicines available: ");
        int medAmount2=value.nextInt();
        value.nextLine();
        System.out.println();
        
        System.out.println("Medicine:"+"\t"+"Price:Rs."+"\t"+"Amount:");
        System.out.println(medName+"\t"+medPrice+"\t"+medAmount);
        System.out.println(medName2+"\t"+medPrice2+"\t"+medAmount2);
         
    }
}