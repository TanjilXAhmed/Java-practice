package assignment3;
import java.util.Scanner;
public class Product {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the id: ");
        int id=input.nextInt();
        System.out.println("ID: "+id);
        input.nextLine();
        System.out.print("Enter the title: ");
        String title=input.nextLine();
        System.out.println("Title: "+title);
        System.out.print("Enter the price: ");
        String price=input.nextLine();
        System.out.println("Price: "+price);
        System.out.print("Enter the description: ");
        String description=input.nextLine();
        System.out.println("Descriptione: "+description);
        System.out.print("Enter the category: ");
        String category=input.nextLine();
        System.out.println("Category: "+category);
    }
}
