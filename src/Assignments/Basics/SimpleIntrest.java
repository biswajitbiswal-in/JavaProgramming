package Assignments.Basics;

import java.util.Scanner;

public class SimpleIntrest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your prinicpal amount : ");
        float p = sc.nextFloat();
        System.out.print("Enter your Intrest Rate amount : ");
        float r = sc.nextFloat();
        System.out.print("Enter your Time to return : ");
        float t = sc.nextFloat();

       float SI = ((p*r*t)/100)+p;

        System.out.println(SI+ " This is your Total Return Ammount");


    }
}
