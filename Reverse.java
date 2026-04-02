import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your term: ");
        String term = input.nextLine(), reverse = "";
        int strL = term.length();
        int i;
        for (i = (term.length() - 1); i >= 0; i--) {
            reverse = reverse + term.charAt(i);
        }
        System.out.println(reverse + " is the reversed string.");
    }
}
