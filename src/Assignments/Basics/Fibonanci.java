//7.To calculate Fibonacci Series up to n numbers.
package Assignments.Basics;

import java.util.Scanner;

public class Fibonanci {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to find the series upto n:");
        int num = sc.nextInt();

       int first = 0;
       int second = 1;
       for(int i=1;i<=num;i++){
           System.out.println(first+" ");

           int next = first + second;
           first = second;
           second = next;
       }
    }
}
