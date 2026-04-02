import java.util.Scanner;

public class Reversenumber {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.print("Kindly input your number: ");
        int n= in.nextInt();
        int rev=0;
        while (n>0){
            int rem= n%10;
            rev= rev*10+rem;
            n/=10;
        }
        System.out.println(rev);
    }
}
