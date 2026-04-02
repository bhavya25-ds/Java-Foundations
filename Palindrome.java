import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Enter your term: ");
        String str= input.nextLine();
        String reverse= "";
        int strLength= str.length();
        for (int i = (strLength-1); i>=0; i--) {
            reverse= reverse + str.charAt(i);
        }
        if (str.toLowerCase().equals(reverse.toLowerCase())){
            System.out.println(str+ " is a palindrome.");
        }
        else {
            System.out.println(str + " is not a palindrome");
        }
    }
}
