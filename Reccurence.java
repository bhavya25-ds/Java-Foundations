import java.util.Scanner;

public class Reccurence {
    public static void main(String[] args) {
        /*
        Q. To check how many times a specific number is being repeated
        in the given input.
         */
        Scanner in= new Scanner(System.in);
        System.out.print("Kindly enter the input number: ");
        int n= in.nextInt();
        System.out.print("Kindly enter the number whose frequency you want: ");
        int m= in.nextInt();
        int count= 0;

        while (n>0){
            int rem= (int) (n%10);    //last digit
            if (rem==m){
                count++;
            }
            n=n/10;
        }
        System.out.println( m + " appeared " + count + " times in your input.");
    }
}
