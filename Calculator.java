import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //take input from the user until they press X or x
        int ans= 0;
        while (true) {
            //take the operator as input
            System.out.print("Enter the operator: ");
            char op= in.next().trim().charAt(0);
            if (op== '+' || op=='-' || op== '*' || op== '/' || op== '%') {
                //input two numbers
                System.out.print("Kindly enter the two numbers: ");
                int num1= in.nextInt();
                int num2= in.nextInt();
                System.out.println();

                if (op== '+'){
                    ans= num1+num2;
                }
                if (op== '-'){
                    ans= num1-num2;
                }
                if (op== '*'){
                    ans= num1*num2;
                }
                if (op== '/'){
                    if (num2!=0){
                        ans= num1/num2;
                    }
                    else{
                        System.out.println("Division by 0 is not possible.");
                    }
                }
                if (op== '%'){
                    ans= num1%num2;
                }
            } else if (op=='X' || op== 'x') {
                System.out.println("Operation ended");
                break;
            } else{
                System.out.println("Invalid operation!");
            }
            System.out.println(ans);
        }
    }
}
