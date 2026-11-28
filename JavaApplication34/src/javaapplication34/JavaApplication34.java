
package javaapplication34;
import java.util.Scanner;
public class JavaApplication34 {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int r,temp;
        temp=n;
        while(temp!=0){
            r=temp%10;
            System.out.print(r);
            temp=temp/10;
        }
        System.out.println();
    }
    
}
