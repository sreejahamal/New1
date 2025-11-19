
/**
 * Write a description of class abc here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class abc
{
    int age;        //instance variable
    static int agr;     //static variable
    
    public static void main(String args[])
    {
        int qty;        //local variable
        System.out.println("program");
        
        //<className> <variable>=new <className>();
        abc w1=new abc();
        
        //System.out.println(age);        //error
        System.out.println(w1.age);
        
        
    }
}