
package celsiustofahrenheitconverter;
import java.util.Scanner;

public class CelsiusToFahrenheitConverter {

    
    public static void main(String[] args) {
     Scanner inp=new Scanner (System.in);
     double cels,fah;
     System.out.println("Enter the temperature in Celsius to convert it to Fahrenheit");
     cels=inp.nextDouble();
     fah=(cels*9/5+32);
        System.out.println("The temperature in Fahrenheit is "+fah+"F");   
        
        
        
        
    }
    
}
