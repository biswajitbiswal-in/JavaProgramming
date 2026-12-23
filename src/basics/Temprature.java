package basics;

import java.util.Scanner;

public class Temprature {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter temprature in celcius:");
        float temp = sc.nextFloat();


        float tempF = (temp * 9/5)+32;
        System.out.println("temp in farhenhiet: "+tempF);
    }
}
