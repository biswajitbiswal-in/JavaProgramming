//5.Take 2 numbers as input and print the largest number.
package Assignments.Basics;

import java.util.Scanner;

public class LargestNum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your First number");
        float num1 = sc.nextFloat();
        System.out.print("Enter your Second number");
        float num2 = sc.nextFloat();

            if(num1 > num2){
                System.out.println("num1 is greater than second number:"+num1);
            }else if(num2 > num1){
                System.out.println("Num2 is greater than num1:"+num2);
            }else{
                System.out.println("Both number are same:  "+"num1:"+num1+"num2:"+num2);
            }
    }
}
