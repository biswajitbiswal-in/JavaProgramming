//2.Take name as input and print a greeting message for that particular name.
package Assignments.Basics;

import java.util.Scanner;

public class Inputname {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name : ");
        String Name= sc.nextLine();

        System.out.println("Hey "+Name + " Welcome to our Company");
    }
}
