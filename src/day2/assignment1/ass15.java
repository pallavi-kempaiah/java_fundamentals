package day2.assignment1;
//A delivery van carries 10 parcels. Each small parcel weighs 4 kg and each large parcel weighs 6 kg. The total weight recorded is 55 kg.
//
//Task: Find the number of small and large parcels, or print "Cannot be determined" if invalid.
//
//Sample Input: parcels = 10, totalWeight = 55
//
//Expected Output:
//
//Plaintext
//Cannot be determined

public class ass15 {
    public static void main(String[] args) {
        int total=10;
        int weight=55;
        boolean found=false;
        for (int six=0;six<=total;six++){
            int four=total-six;
            if((6*six)+(four*4)==weight){
                System.out.println("number of six coins:" +six);
                System.out.println("number of four coins:" +four);
                found=true;
                break;
            }
        }
        if (!found){
            System.out.println("cannot be determined!");
        }
    }
}
