package assignment4;
import java.util.Scanner;
public class Assignment4 {
    public static void main(String[] args) {

    Scanner input = new Scanner(System.in); {
      int phoneprice = 1800;
      System.out.print("Enter the number of installment: ");
      int numberofinstallment=input.nextInt();
      double installmentpermonth=((double)1800/numberofinstallment);
      System.out.println("Monthly installment amount: "+installmentpermonth + " euros");
    }
  }
}
