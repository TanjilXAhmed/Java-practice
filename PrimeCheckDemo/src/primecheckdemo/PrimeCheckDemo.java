
package primecheckdemo;
import java.util.Scanner;
public class PrimeCheckDemo {

    public static void isPrime(int num) {
        if (num <= 1) {
            System.out.println("Enter positive number.");
        }
        int count=0;
        int i = 2;
        while (i <= num / 2) {
            if (num % i == 0) {
               count++;
               break;
            }
            i++;
        }
        if(count==0){
            System.out.println("Prime nuber.");
        }else{
            System.out.println("Not prime number.");
        }
        
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        isPrime(number);
        

        
    }
    
}
