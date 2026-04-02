import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Summ {
    public static void main(String[] args) {
        //functions are called methods in java
        //Q. Take input from two numbers and print the sum
        Scanner in= new Scanner(System.in);
        System.out.println("Enter two numbers to find their sum:- ");
        System.out.print("Enter the first number: ");
        float a= in.nextFloat();
        System.out.print("Enter the second number: ");
        float b= in.nextFloat();
        float sum= a+b;
        System.out.println("The sum of "+a+" and "+b+" is "+sum);

    }
}