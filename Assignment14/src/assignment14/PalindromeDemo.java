package assignment14;
import java.util.Scanner;
public class PalindromeDemo {
   public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start (m): ");
        int m = sc.nextInt();

        System.out.print("Enter end (n): ");
        int n = sc.nextInt();

        int num = m;
        int count = 0;

        System.out.println("\nPalindrome numbers between " + m + " and " + n + ":");

        while (num <= n) {
            int temp = num;
            int reverse = 0;

            // Reverse the number
            while (temp != 0) {
                int r = temp % 10;
                reverse= reverse * 10 + r;
                temp /= 10;
            }

            // Check if palindrome
            if (reverse == num) {
                System.out.print(num + " ");
                count++;
            }

            num++;
        }

        System.out.println("\n\nTotal palindrome numbers: " + count);
    } 
}
