package day2.assignment2;
//Implement a program to find out whether a number is a seed of another number.
//
//A number X is said to be a seed of number Y if multiplying X by its every digit equates to Y.
//
//E.g.: 123 is a seed of 738 as 123*1*2*3 = 738
//
//
//
//Sample Input and Output
import java.util.Scanner;
public class ass22 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of x:");
        int x=sc.nextInt();
        System.out.println("enter the value of y:");
        int y=sc.nextInt();
        int mul=x;
        int orig=x;
        while(x>0){
            int digit=x%10;
            mul*=digit;
            x=x/10;
        }
        if(mul==y){
            System.out.println(orig + " is a seed of " + y);
        }else{
            System.out.println(orig + " is not a seed of " +y);
        }
    }
}
