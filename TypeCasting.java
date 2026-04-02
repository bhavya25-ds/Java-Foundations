import java.util.Scanner;

import static java.lang.System.in;

public class TypeCasting {
    public static void main(String[] args) {
        Scanner input = new Scanner(in);
       //  float num = input.nextFloat();

        // 1. type should be compatible
        // 2. destination type should be greater than the source type.
        // float> int. string> character.
        // int to float- TYPE CASTING or NARROWING CONVERSION is done

        //TYPE CASTING
        int num= (int)(67.49f);
        // all decimal will be ignored and only the integer value will be taken.
        System.out.println(num);

        //AUTOMATIC TYPE PROMOTION IN EXPRESSIONS
        int a = 258;
        //byte b= (byte) (a);
        // max range/value of byte is 256
       // System.out.println(b);

        byte x = 50;
        //b= (byte)(b*2);
        // in the second line, b becomes int and since we introduced it as byte, without casting, we can not input int value in the b 'byte' varibale.

        //int number = 'A';
        System.out.println("नमस्ते");
        //prints the ascii value of char A
        // rules or evaluations necessary for TYPE PROMOTION
        //1. all the byte short and character values are promoted to integer.
        //2. if any one of the operands is long, the whole promotion will be promoted to long.
        // if it is float or double, then the whole will be promoted to float or double.
        byte b= 42;
        char c= 'a';
        short s= 1024;
        int i = 50000;
        float f= 5.67f;
        double d= 0.4855;
        double result= (f * b) + (i / c) - (d*s);
        // float + integer - double= double (as it is the greatest one)
        System.out.println((f * b)+ " " + (i / c) +" " +(d*s));
        System.out.println(result);
    }
}
