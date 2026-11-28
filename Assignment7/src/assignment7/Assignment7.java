package assignment7;
import java.util.Scanner;
public class Assignment7 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Techer: Do you love java?");
        System.out.print("Me: ");
        char s=input.next().charAt(0);
        if(s=='y'||s=='Y'){
            System.out.println("Teacher: You are a java lover.");
        }else{
            System.out.println("You are not a java lover.");
        }
    }
}
