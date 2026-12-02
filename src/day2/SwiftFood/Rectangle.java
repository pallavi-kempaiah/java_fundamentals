package day2.SwiftFood;
//Problem Statement
//Implement a class Rectangle with the instance variables and methods mentioned below.
//
//
//
//Method Description
//
//calculateArea()
//
//Calculate and return the area of the rectangle. The area should be rounded off to two decimal digits.
//
//calculatePerimeter()
//
//Calculate and return the perimeter of the rectangle. The perimeter should be rounded off to two decimal digits.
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
public class Rectangle {
    public float length;
    public float width;

    public float getLength() {
        return length;
    }

    public void setLength(float length) {
        this.length = length;
    }

    public float getWidth() {
        return width;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public double calculateArea() {
        double area = this.length * this.width;
        return Math.round(area * 100.0) / 100.0;
    }

    public double calculatePerimeter() {
        double perimeter = 2 * (this.length + this.width);
        return Math.round(perimeter * 100.0) / 100.0;
    }
}
class Testt{
    public static void main(String args[]) {
        Rectangle rectangle = new Rectangle();
        rectangle.setLength(12f);
        rectangle.setWidth(5f);

        System.out.println("Area of the rectangle is " + rectangle.calculateArea());
        System.out.println("Perimeter of the rectangle is " + rectangle.calculatePerimeter());
    }
}
