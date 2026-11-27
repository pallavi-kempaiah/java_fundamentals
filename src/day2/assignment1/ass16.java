package day2.assignment1;
//A student attempted 30 questions on a test. Every correct answer gives +4 marks, and every wrong answer deducts 1 mark (-1). The student scored 95 marks.
//
//Task: Find how many questions were answered correctly and how many were wrong. If no valid integer solution exists, print "Invalid score".
//
//Sample Input: attempted = 30, score = 95
//
//Expected Output:
//
//Plaintext
//Correct=25
//Wrong=5
public class ass16 {
    public static void main(String[] args) {
        int attempt=30;
        int score=95;
        boolean found=false;
        for(int n=0;n<=attempt;n++){
            int p=attempt-n;
            if((-1*n)+(4*p)==score){
                System.out.println("number of questions wrong is:" +n);
                System.out.println("number of questions right is:" +p);
                found=true;
                break;
            }
        }
        if (!found){
            System.out.println("invalid input!");
        }
    }
}
