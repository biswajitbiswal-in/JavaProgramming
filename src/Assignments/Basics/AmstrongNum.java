//9.To find Armstrong Number between two given number.
package Assignments.Basics;

import java.util.Scanner;

public class AmstrongNum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        for (int num = start; num <= end; num++) {

            int temp = num;
            int count = 0;

            // Step 1: Count the digits
            while (temp > 0) {
                count++;
                temp = temp / 10;
            }

            temp = num;
            int sum = 0;

            // Step 2: Extract digits and calculate powers
            while (temp > 0) {
                int digit = temp % 10;

                sum += Math.pow(digit, count);

                temp = temp / 10;
            }

            // Step 3: Check Armstrong number
            if (sum == num) {
                System.out.println(num);
            }
        }

    }
}