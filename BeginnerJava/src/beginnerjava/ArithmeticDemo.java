package beginnerjava;
import java.util.Scanner;
public class ArithmeticDemo {
  public static void main(String[] args){
      Scanner input=new Scanner(System.in);
      System.out.print("Enter number 1: ");
      int number1=input.nextInt();
      System.out.print("Enter number 2: ");
      int number2=input.nextInt();
      System.out.println("Add: "+(number1+number2));
      System.out.println("Sub: "+(number1-number2));
      int result1=number1*number2;
      System.out.println("Multi: "+result1);
      System.out.println("Div: "+((double)number1/number2));
      int result2=number1%number2;
      System.out.println("Reminder: "+result2);
  } 
}
