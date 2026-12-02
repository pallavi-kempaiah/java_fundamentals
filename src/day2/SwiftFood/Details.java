package day2.SwiftFood;
//Problem Statement
//
//Create a new class Restaurant in the Java project SwiftFood with the instance variables and methods mentioned below.
//
//
//
//Method Description
//
//displayRestaurantDetails()
//
//Display the details of the restaurant (the values of the member variables)
//
//Create an object of the Restaurant class, initialize the instance variables, and invoke the displayRestaurantDetails() method in the main() method of the Tester class.
//
//
//
//Sample Output
public class Details {
    String restaurantName;
    long restaurantNumber;
    String restaurantAdress;
    float rating;

    public Details(){
        this.restaurantName="MC Downalds";
        this.restaurantNumber=4485948393L;
        this.restaurantAdress="13th street nayandahlli";
        this.rating=4.0f;
    }
    public void displayRestauratDetails(){
        System.out.println("Restaurant Details\n**********************");
        System.out.println("Restaurant Name: " + restaurantName);
        System.out.println("Restaurant Contact Number:" +restaurantNumber);
        System.out.println("Restaurant adress: " +restaurantAdress);
        System.out.println("Rating of Restaurant :" +rating);
    }
}
class rest{
    public static void main(String[] args) {
        Details d=new Details();
        d.displayRestauratDetails();
    }
}