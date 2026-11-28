package beginnerjava;
import java.util.Scanner;
public class Celstofarenheit {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter celcius: ");
        double cels=input.nextDouble();
        double far=1.8*cels+32;
        System.out.println("Farenheit: "+far);
    }
}
