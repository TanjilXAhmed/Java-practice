package beginnerjava;
import java.util.Scanner;
public class InputDemo {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the number 1: ");
        int number1=input.nextInt();
        System.out.println("The number 1 is: "+number1);
        System.out.print("Enter the number 2: ");
        int number2=input.nextInt();
        System.out.println("The number 2 is: "+number2);
        System.out.print("Enter the number 3: ");
        float number3=input.nextFloat();
        System.out.println("The number 3 is: "+number3);
        input.nextLine();
        System.out.print("Enter your name: ");
        String name=input.nextLine();
        System.out.println("Your name: "+name);   
    }
}
