package day2.assignment2;
//Implement a program to display the below pattern.
//
//*****
//
//****
//
//***
//
//**
//
//*
public class ass26 {
    public static void main(String[] args) {
        for(int i=5;i>=1;i--){
            String star="*";
            for(int j=1;j<=i;j++){
                System.out.print(star);
            }
            System.out.println();
            System.out.println();
        }
    }
}
