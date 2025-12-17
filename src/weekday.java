package weekday;
import java.util.Scanner;
public class weekday {
    public static void main(String[] args) {
        int week;
        System.out.println(" Enter your week:-");
        Scanner sc = new Scanner(System.in);
        week = sc.nextInt();
        switch (week) {
            case 0:
                System.out.println(" SUNDAY");
                break;
            case 1:
                System.out.println("  MONDAY");
                break;
            case 2:
                System.out.println(" TUESDAY");
                break;
            case 3:
                System.out.println(" WEDNESDAY");
                break;
            case 4:
                System.out.println("  THURSDAY");
                break;
            case 5:
                System.out.println("  FRIDAY");
                break;
            case 6:
                System.out.println(" SATURDAY");
                break;
            default:
                System.out.println(" Enter your week 0 to 6");


        }


    }
}



