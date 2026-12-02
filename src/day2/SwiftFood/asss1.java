package day2.SwiftFood;
//Problem Statement
//Implement a class Calculator with the method mentioned below.
//
//
//
//Method Description
//
//findAverage()
//
//Calculate the average of three numbers
//
//Return the average rounded off to two decimal digits
//​​​​
//
//Test the functionalities using the provided Tester class.
//
//
//
//Sample Input and Output
//
//
//
//
//
//Hint:  For round-off to two decimal digits:
//
//double num1 = 65, num2 = 175;
//double num3 = num1/num2;
//System.out.println(Math.round(num3*100.0)/100.0);
//
//
//
//Download the Java project from here to solve this exercise in Eclipse.
//
//You can download the Java projects for all the exercises and assignments here.
public class asss1 {
    public double findAverage(double num1, double num2, double num3) {
        double average = (num1 + num2 + num3) / 3.0;
        double result = Math.round(average * 100.0) / 100.0;
        return result;
    }
}
   class demo{
        public static void main(String[] args) {
            asss1 as=new asss1();
            double res=as.findAverage(15,20,30);
            System.out.println(res);
        }

    }

