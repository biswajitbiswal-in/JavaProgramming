package LoopsAndConditions;

import java.util.Scanner;

public class calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int ans= 0;

        while(true) {
            char op = sc.next().trim().charAt(0);
            if (op == '+' || op == '-' || op == '*' || op == '%' || op == '/') {
                System.out.print("Enter your first number:");
                int num1 = sc.nextInt();
                System.out.print("Enter your second number:");
                int num2 = sc.nextInt();
                if (op == '+') {
                    ans = num1 + num2;
                } else if (op == '-') {
                    ans = num1 - num2;
                } else if (op == '*') {
                    ans = num1 * num2;
                } else if (op == '%') {
                    ans = num1 % num2;
                } else if (op == '/') {
                    ans = num1 / num2;
                } else{
                    System.out.println("invalid thing");
                }
            }else if (op == 'x' || op == 'X') {
                break;
            }else{
                System.out.println("Invalid operation");

            }System.out.println(ans);
        }
    }
}
