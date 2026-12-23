//4.Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)

package Assignments.Basics;

import java.util.Scanner;

public class InputOperator {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your First Num:");
        double num1 = sc.nextDouble();
        System.out.print("Enter your Second Num:");
        double num2 = sc.nextDouble();

        System.out.print("Enter what you want to do: (+, -, *, /) ");
        String Operator = sc.next();
        double result = 0;
        if (Operator.equals("+")) {
            result = num1 + num2;
        } else if (Operator.equals("=")) {
            result = num1 - num2;
        } else if (Operator.equals("*")) {
            result = num1 * num2;
        } else if (Operator.equals("/")) {
                result = num1 / num2;
        }
        System.out.println("Your operator is - "+ Operator+" ||result : "+ result);
    }
}
