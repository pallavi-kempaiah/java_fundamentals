package day2.SwiftFood;

public class swift {
    double customerId;
    String customerName;
    long contactNumber;
    String Adress;

    public swift(double Id,String Name,long Number,String Adress){
        this.customerId=Id;
        this.customerName=Name;
        this.contactNumber=Number;
        this.Adress=Adress;
    }

    public swift(String Name,long Number,String Adress){
        this.customerName=Name;
        this.contactNumber=Number;
        this.Adress=Adress;
    }
    public void Display(){
        System.out.println("Display customer details\n*******************");
        System.out.println("Customer ID:" +customerId);
        System.out.println("Customer Name:" + customerName);
        System.out.println("Customer Number:" +contactNumber);
        System.out.println("customer Address:" +Adress);
    }
}
class Test{
    public static void main(String[] args) {
        swift s=new swift(345678,"pallavi",456793938,"13th street nayandahalli");
        s.Display();
    }
}