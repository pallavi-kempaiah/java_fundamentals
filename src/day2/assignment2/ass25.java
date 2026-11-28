package day2.assignment2;
//Implement a program to find and display the least common multiple (LCM) of two whole numbers.
//Least Common Multiple (LCM) of two numbers, num1 and num2 is the smallest positive number that is divisible by both num1 and num2.
//
//
//
//Sample Input and Output
import java.util.Scanner;
public class ass25 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number one :");
        int num1=sc.nextInt();
        System.out.println("enter number two :");
        int num2=sc.nextInt();
        int a=Math.abs(num1);
        int b=Math.abs(num2);
        if(a==0||b==0){
            System.out.println("LCM is : 0");
        }else{
            int max=Math.max(a,b);
            int lcm=max;
            while(lcm % a != 0 || lcm % b != 0){
                lcm+=max;
            }
            System.out.println("lcm of " + num1 + " and " + num2 + " is : " +lcm);
        }
        sc.close();
    }

}
