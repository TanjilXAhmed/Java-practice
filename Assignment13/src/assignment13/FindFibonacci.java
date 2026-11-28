package assignment13;
import java.util.Scanner;
public class FindFibonacci {
   public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num, first=0, second=1, fibo=0;
        System.out.print("?th Fibonacci number do you want: ");
        num = input.nextInt();
        for(int i=3; i<=num; i++){ 
        fibo= first+ second;
        first = second;
        second = fibo;
         }
        System.out.println("Your "+num+"th Fibonacci  number is: "+fibo);
    }
} 

