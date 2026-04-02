import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Enter the Principal Amount: ");
        float p= input.nextFloat();
        System.out.print("Enter the annual rate of interest: ");
        float r= input.nextFloat();
        System.out.print("Enter the number of years: ");
        float t= input.nextFloat();
        float si= (p*r*t)/100;
        System.out.println("The Simple Interest for your conditions are:" + si);
    }
}
