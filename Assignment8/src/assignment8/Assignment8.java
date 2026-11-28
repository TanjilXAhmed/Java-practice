package assignment8;
import java.util.Scanner;
public class Assignment8 {
   public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Interviewer: Have you complete your master's?");
        System.out.print("Me: ");
        char s1=input.next().charAt(0);
        System.out.println("Interviewer: Are you fluent in English?");
        System.out.print("Me: ");
        char s2=input.next().charAt(0);
        if(s1=='y' && s2=='y'){
            System.out.println("Interviewer: You are eligible for the job.");
        }else{
            System.out.println("You are not eligible for the job.");
        }
    }
    
}
