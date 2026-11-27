package day2.assignment1;
//coin box

import java.util.Scanner;
public class ass13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of coins:");
        int c=sc.nextInt();
        System.out.println("enter total amount:");
        int t=sc.nextInt();
        boolean found =false;
        for(int five=0;five<=c;five++){
            int ten=c-five;
            if((5*five)+(10*ten)==t){
                System.out.println("number of 5 ruppee coin is:" +five);
                System.out.println("number of 10 ruppe coin is:" +ten);
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("number of coins cannot be found enter valid input!");
        }
    }
}
