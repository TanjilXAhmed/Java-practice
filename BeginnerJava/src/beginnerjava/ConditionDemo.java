package beginnerjava;
import java.util.Scanner;
public class ConditionDemo {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int num1=input.nextInt();
        System.out.print("Enter number 2: ");
        int num2=input.nextInt();
        int large=(num1>num2)?num1:num2;
           System.out.println("Large number: "+large);
        }
}
