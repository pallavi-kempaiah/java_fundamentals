package day2.assignment1;
//Implement a program to find the number of rabbits and chickens in a farm. Given the number of heads and legs of the chickens and rabbits in a farm, identify and display the number of chickens and rabbits in the farm.
//
//If the given input cannot make a valid number of rabbits and chickens, then display an appropriate message.
//
//
//
//Sample Input and Output
import java.util.Scanner;
public class ass11 {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of heads:");
        int heads=sc.nextInt();
        System.out.println("enter number of legs:");
        int legs=sc.nextInt();
        boolean found=false;
        for (int chickens=0;chickens<=heads;chickens++){
            int rabbits=heads-chickens;
            if ((chickens*2)+(rabbits*4)==legs) {
                System.out.println("number of chockens:" + chickens);
                System.out.println("number of rabbits:" + rabbits);
                found = true;
                break;
            }
        }
        if (!found){
            System.out.println("the number of chickens and rabbits cannot found enter valid numbers!");
        }
    }
}
