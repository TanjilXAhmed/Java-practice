package assignment15;
import java.util.Scanner;
public class Assignment15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start (m): ");
        int m = sc.nextInt();
        System.out.print("Enter end (n): ");
        int n = sc.nextInt();
        int num = m;
        int count = 0;
        System.out.println("\nArmstrong numbers between " + m + " and " + n + ":");
        while (num <= n) {
            int temp = num;
            int sum = 0;
            while (temp != 0) {
                int digit = temp % 10;
                sum += digit * digit * digit;
                temp /= 10;
            }
            if (sum == num) {
                System.out.print(num + " ");
                count++;
            }
            num++;
        }
        System.out.println("\n\nTotal Armstrong numbers: " + count);
    
    }
}
