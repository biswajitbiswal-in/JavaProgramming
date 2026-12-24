//6.Input currency in rupees and output in USD.
package Assignments.Basics;

import java.util.Scanner;

public class InrToUsd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        float rate = 0.01076644f;
        System.out.print("Enter your ammount in INR:");
        int inr = sc.nextInt();

        float usd = inr * rate;
        System.out.println("This is your amount usd:"+usd);
    }
}
