import java.util.Scanner;

public class Casecheck {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        /*there is no input program for char only so we have to take
        string input and then trim to take the first character of the
        string.
        .trim- to remove extra spaces.

        Q. WAP to check the case of the case of the first letter of the
           string input by the user.
         */
        System.out.print("Enter your input: ");
        char ch= in.next().trim().charAt(0);
        if (ch >= 'a' && ch <='z'){
            System.out.println(ch + " is lowercase.");
        }
        else if (ch >= 'A' && ch <= 'Z'){
            System.out.println(ch + " is uppercase.");;
        }
        else {
            System.out.println("Invalid input!");
            System.out.println("Kindly enter an alphabet.");
        }
    }
}
