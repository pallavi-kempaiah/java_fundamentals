package day2.assignment2;
//Implement a program to check whether a given number is a lucky number.
//
//A lucky number is a number whose sum of squares of every even-positioned digit (starting from the second position) is a multiple of 9.
//
//E.g. - 1623 = 62+32 = 45 is a multiple of 9 and hence is a lucky number.
//
//
//
//Sample Input and Output

import  java.util.Scanner;
public class ass24 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number :");
        int num=sc.nextInt();
        String digits=Integer.toString(Math.abs(num));
        int sumsquare=0;
        for(int i=1;i<=digits.length();i+=2){
            int digit=digits.charAt(i)-'0';
            sumsquare+=digit*digit;
        }
        if(sumsquare % 9 == 0){
            System.out.println(" the number " + num + " is a lucky number ! ");
        }
        else {
            System.out.println(" the number " + num + " is not a lucky number! ");
        }
        sc.close();
    }
}
