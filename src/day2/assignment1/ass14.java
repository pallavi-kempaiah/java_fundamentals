package day2.assignment1;
//A college fest sold 120 tickets in total—some Student passes at ₹150 each and some General passes at ₹300 each—collecting ₹24,000.
//
//Task: Find how many student and general passes were sold. If invalid, print "No valid combination".
//
//Sample Input: tickets = 120, revenue = 24000
//
//Expected Output:
//
//Plaintext
//StudentPasses=80
//GeneralPasses=40


public class ass14 {
    public static void main(String[] args) {
       int tickets=120;
       int revenue=24000;
       boolean found=false;
       for(int g=0;g<=tickets;g++){
           int s=tickets-g;
           if((150*s)+(300*g)==revenue){
               System.out.println("number of student pass:" +s);
               System.out.println("number of general pass:" +g);
               found=true;
               break;
           }
       }
       if (!found){
           System.out.println("number of studnet passs and general pass cant be found enter the valid input");
       }
    }
}
