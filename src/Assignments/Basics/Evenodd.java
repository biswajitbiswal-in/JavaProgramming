//1.Write a program to print whether a number is even or odd, also take input from the user.

package Assignments.Basics;

import java.util.Scanner;

public class Evenodd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number");
        int number = sc.nextInt();

        if(number % 2 == 0 ){
            System.out.println(number+ "is even");
        }else{
            System.out.println(number+ "is odd");
        }

    }
}
