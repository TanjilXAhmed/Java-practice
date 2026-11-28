package assignment5;
import java.util.Scanner;
public class Voter {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter age: ");
        int age=input.nextInt();
        if(age>=18){
            System.out.println("Valid voter");
        }else{
            System.out.println("Invalid voter");
        }
    }
}
