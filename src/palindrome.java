import java.util.Scanner;

class PalindromeDemo {
    int num, rev = 0, temp;

    void getData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        num = sc.nextInt();
        temp = num;
    }

    void checkPalindrome() {
        while (temp > 0) {
            int rem = temp % 10;
            rev = rev * 10 + rem;
            temp = temp / 10;
        }

        if (rev == num)
            System.out.println(num + " is a Palindrome");
        else
            System.out.println(num + " is Not a Palindrome");
    }
}

public class palindrome {
    public static void main(String[] args) {
        PalindromeDemo p=new PalindromeDemo();
        p.getData();
        p.checkPalindrome();
    }
}
