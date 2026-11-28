package assignment12;
import java.util.Scanner;
public class SumofOddNumbers {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter first number: ");
        int m=input.nextInt();
        System.out.print("Enter second number: ");
        int n=input.nextInt();
        int sum=0;
        for(int i=m;i<=n;i=i+2){
            if(i%2!=0){
                sum+=i;
            }
        }
        System.out.println("Sum of odd numbers from "+m+" to "+n+": "+sum);
    }
}
