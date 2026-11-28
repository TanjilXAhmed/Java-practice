package beginnerjava;
import java.util.Scanner;
public class CapitalSmall {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the character: ");
        char ch=input.next().charAt(0);
        if(ch>='a'&&ch<='z'){
            System.out.println("Small letter.");
        }else if(ch>='A'&&ch<='Z'){
            System.out.println("Capital letter.");
        }else{
            System.out.println("Invalid number.");
        }
    }
}
