import java.util.Scanner;

public class addtwostring {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first name :- ");
        String first = sc.nextLine();
        System.out.print("Enter the last name :- ");
        String Last = sc.nextLine();

        System.out.println("The output is :- \n "+Last+" "+first);
    }
}
