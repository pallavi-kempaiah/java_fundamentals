package day2.SwiftFood;
//Problem Statement
//
//Create a new class Order in the Java project SwiftFood with the instance variables and methods mentioned below.
//
//
//
//Method Description
//
//calculateTotalPrice(int unitPrice)
//
//Calculate the total price by applying a service charge of 5% on the food item ordered and store it in the instance variable totalPrice.
//
//Return the calculated total price.
//
//Create an object of the Order class, initialize the instance variables, invoke the calculateTotalPrice() method and display the values of the instance variables in the main() method of the Tester class.
//
//
//
//Sample Output
public class Unit {
    int orderedId;
    String orderedFood;
    Double totalprice;
    String Status;

    public Unit(){
        this.Status="ordered";
    }
    public Unit(int orderedId,String orderedFood){
        this.orderedId=orderedId;
        this.orderedFood=orderedFood;
        this.Status="ordered";
    }
    public Double calculatetotalPrice(double unitPrice){
         totalprice=unitPrice+(unitPrice*(5.0/100));
        System.out.println("Order Details ");
        System.out.println("order Id: " + orderedId);
        System.out.println("Ordered Food: " + orderedFood);
        System.out.println("order status : " + Status);
        System.out.println("total price is:");
        return totalprice;
    }
}
class TestP {
    public static void main(String[] args) {
        Unit in1=new Unit();
        System.out.println("status of order : " + in1.Status);
        Unit in = new Unit(1001, "Pizza");
        System.out.println(in.calculatetotalPrice(100));
    }
}
