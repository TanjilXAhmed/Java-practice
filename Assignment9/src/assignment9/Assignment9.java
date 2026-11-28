package assignment9;
import java.util.Scanner;
public class Assignment9 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter your digit: ");
        int digit=input.nextInt();
        switch(digit){
            case 0:
                System.out.println("The system is set in Bangla.");
            break;
            case 1:
                System.out.println("The system is set in Hindi.");
            break;
            case 2:
                System.out.println("The system is set in Urdu.");
            break;
            default:
                System.out.println("The system is set in English.");
        }
    }
    
}
