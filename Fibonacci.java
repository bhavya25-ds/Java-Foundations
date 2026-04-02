import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Enter the number of terms in fibonacci series: ");
        int n= input.nextInt();
        int firstTerm= 0;
        int secondTerm= 1;
        System.out.print("The series is given below: ");
        for (int i=0; i<n; i++) {
            System.out.print(firstTerm+ " ");
            int nextTerm= firstTerm + secondTerm;
            firstTerm= secondTerm;
            secondTerm= nextTerm;
        }
    }
}
