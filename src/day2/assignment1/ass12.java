package day2.assignment1;
//cars and bikes
import java.util.Scanner;
public class ass12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number of vehicles(v):");
        int v=sc.nextInt();
        System.out.println("enter number of wheels(w):");
        int w=sc.nextInt();
        boolean found=false;
        for(int car=0;car<=v;car++){
            int bike=v-car;
            if((car*4)+(bike*2)==w){
                System.out.println("number of cars:" +car);
                System.out.println("number of bike:" +bike);
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("number of cars and bikes cant be found give valid input!");
        }
    }
}
