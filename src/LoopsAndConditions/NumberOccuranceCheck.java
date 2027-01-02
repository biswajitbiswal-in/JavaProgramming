package LoopsAndConditions;

import java.util.Scanner;

public class NumberOccuranceCheck {
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int check = sc.nextInt();

        int count = 0;
        for(int i = 1;num !=0 ;i++){
            int digit = num%10;
            if(digit == check){
                count++;
            }
            num = num/10;
        }
        System.out.println(count);
    }
}
