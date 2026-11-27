package day2.assignment2;
//Implement a program to find out whether a number is divisible by the sum of its digits.
//
//Display appropriate messages.
//
//
//
//Sample Input and Output

import java.util.Scanner;
public class ass21 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int num=sc.nextInt();
        int sum=0;
        int orig=num;
        while (num>0){
            int digit=num%10;
            sum+=digit;
            num=num/10;
        }
        boolean total=orig%sum==0;
        if(!total){
            System.out.println(orig + " is not divisible by its sum! ");
        }
        else {
            System.out.println(orig + " is  divisible by its sum !");
        }
    }
}
