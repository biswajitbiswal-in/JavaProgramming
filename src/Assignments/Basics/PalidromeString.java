//8.To find out whether the given String is Palindrome or not.
package Assignments.Basics;

import java.util.Scanner;

public class PalidromeString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the word to check if that string is palidrome or not:");
        String word = sc.next();

        int start = 0;
        int end = word.length()-1;
        boolean isPalidrome = true;

        for(int i = 0;i<=word.length();i++){
        if(word.charAt(start) != word.charAt(end)){
            isPalidrome = false;
            break;
            }
        start++;
        end--;
        }
        if(isPalidrome){
            System.out.println(word+" <-it it palidrome");
        }else{
            System.out.println(word+ " <-it is not palidrome");

        }
    }
}
