package day2.assignment2;
//Implement a program to check whether a given number is an Armstrong number.
//
//An Armstrong number is an n-digit number that is equal to the sum of the nth powers of its individual digits.
//
//E.g.: 371 is an Armstrong number as 33 + 73 + 13=371
//
//        1634 is an Armstrong number as 14 + 64 + 34+ 44=1634
//
//Hint
//
//Use Math.pow(double a, double b) method to calculate the power of a number
//
//
//Sample Input and Output

import java.util.Scanner;
public class ass23 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number :");
        int num=sc.nextInt();
        int orig=num;
        int mul=0;
        while(num>0){
            int digit=num%10;
            mul+=Math.pow(digit,3);
            num=num/10;
        }
        if(mul==orig){
            System.out.println(orig + " is an armstrong number!");
        }
        else{
            System.out.println(orig + " is not an armstrong number!");
        }
        sc.close();
    }
}
