package assignment18;
import java.util.Scanner;
public class Assignment18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] weekdays ={"MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIday", "SATURDAY", "SUNDAY"};
        System.out.print("Enter day number(1-7): ");
        int daynumber = input.nextInt();
        for (int i = 0; i < weekdays.length; i++) {
            if (daynumber == i + 1) {
                System.out.println(weekdays[i]);
            }
        }
    }
}
