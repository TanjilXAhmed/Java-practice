package beginnerjava;
import java.util.Scanner;
public class AssignmentDemo {
    public static void main(String[] args){
       Scanner input=new Scanner(System.in);
       System.out.print("Enter x: "); //x=5
       int x=input.nextInt();
       System.out.print("Enter y: "); //y=3
       int y=input.nextInt();
       x+=y; //x=x+y=8
       System.out.println("Add: "+x);
       x-=y; //x=x-y=5
       System.out.println("Sub: "+x);
       x*=y; //x=x*y=15
       System.out.println("Multi: "+x);
       x/=y; //x=x/y=5
       System.out.println("Div: "+x);
       x%=y; //x=x%y=2
       System.out.println("Reminder: "+x);
    }
}
