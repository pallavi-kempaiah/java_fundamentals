package day2.SwiftFood;
//Implement a class Calculator with the instance variable and method mentioned below.
//
//
//
//Method Description
//
//sumOfDigits()
//
//Calculate and return the sum of the digits of the num member variable
//
//Test the functionalities using the provided Tester class.
//
//
//
//Sample Input and Output
//
//
//
//Download the Java project from here to solve this assignment in Eclipse.
public class Sum {
    int num;
    int sum=0;
    public int sumOfDigits(){
        while(num>0){
            int digit=num%10;
            sum+=digit;
            num=num/10;
        }
        return sum;
    }
}
class digit{
    public static void main(String[] args) {
        Sum sc=new Sum();
        Sum sc1=new Sum();
        sc.num=123;
        System.out.println(sc.sumOfDigits());
        sc1.num=6547;
        System.out.println(sc1.sumOfDigits());
    }
}
