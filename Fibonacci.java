import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.print("Enter the number for fibonacci sequence: ");
        int n= in.nextInt();
        int firstterm=0, secondterm=1, num=2;
        while (num <= n) {
            int temp = secondterm;
            secondterm= secondterm+firstterm;
            firstterm=temp;
            num++;
        }
        System.out.println(secondterm);

    }
}
