package LoopsAndConditions;

import java.util.Scanner;

public class fibonaci {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int first = 0;
        int second = 1;

        for(int i = 1;i<=num;i++){

            int next = second;
            second = first + second;
            first = next;

        }
        System.out.println(first);


    }

}
