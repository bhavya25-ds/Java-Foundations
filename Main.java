import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*
        FOR LOOP
        contains the initialisation (assigning a variable),
        condition, and increment/ decrement in the bracket before
        starting the main body

        #######
        Used when you know how many times the loop is going to run.

        WHILE LOOP
        contains the initialisation before and then we introduce the
        while loop. In the bracket, condition is introduced. In the main
        body, the main program to be followed is written first and then
        the increment/ decrement part.

        #######
        Used when you don't know how many times the loop is going to run.
        Also when you want your code to look cleaner.

        DO-WHILE LOOP
        syntax-

        do {
            body
        } while (condition);

        used when you want to run the loop atleast once.
         */
        // Q. Find the largest of the three numbers.

        Scanner in = new Scanner(System.in);
        System.out.println("Kindly enter the numbers: ");

        int a= in.nextInt();
        int b= in.nextInt();
        int c= in.nextInt();

        //assuming a is the largest value OUTSIDE the if loop.
        int max= Math.max(c, Math.max(a,b));

        System.out.println(max + " is the largest among the three numbers.");
    }
}