import java.util.Scanner;

/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
    public static void main(String [] args){
        
        double litres = 1000;
        System.out.println("The current water level is: " + litres);
        
        String hasExceeded=(litres >= 1000)? "WARNING: Water level has reached 1000L or more!" :  "Status: Normal";
        System.out.println(hasExceeded);
        
    }
}