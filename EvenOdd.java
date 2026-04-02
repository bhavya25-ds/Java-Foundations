import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Please enter the number: ");
        int n=  input.nextInt();
        if (n<=0) {
            System.out.println("Negative numbers or zeros are not allowed.");
        }
        else if (n%2 == 0){
            System.out.println("The number is even.");
        }
        else {
            System.out.println("The number is odd.");
        }
    }
}
