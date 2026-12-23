package basics;

import java.util.Scanner;

public class TypeConversion {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
//        float num1 = sc.nextFloat();
//        System.out.print(num1);


        //Type casting
        int num = (int)(23.78f);
//        System.out.println(num);

        //Automatic type promotion in expression
//        int a = 257;
//        byte b = (byte)(a);//257 % 256 = 1
//        System.out.println(b);


//        byte a = 40;
//        byte b = 50;
//        byte c = 100;

//        int d = (a * b) / c;
//        System.out.println(d);

//        byte e = 5;
//        e = e +8;


        int n = 'A';
        System.out.println(n);



        byte b = 10;
        char c = 'a';
        short s =12;
        int i = 45;
        float f = 4.5f;
        double d = 0.123567;

        double result = (f * b)+(i/c)+(d * s );
        System.out.println( (f * b)+"  "+(i/c)+"  "+(d * s ));
        System.out.println(result);

    }
}
