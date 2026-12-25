//Reversing the string
package Assignments.Basics;

import java.util.Scanner;

public class StringReverse {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your string to reverse:");
        String word = sc.next();

        int end = word.length()-1;
        for(int i = end;i>=0;i--){
            System.out.print(word.charAt(i));
        }
    }
}
