package com.pluralsight;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        //display employee payroll calculation process//
        //Ask for employee full name
        System.out.println("Enter full name:");
        String fullName = scanner.nextLine();
        //Ask for work hours//
        System.out.println("Enter employee work hours:");
        int workHours = scanner.nextInt();
        //Ask for pay rate//
        System.out.println("Enter pay rate:");
        float payRate = scanner.nextFloat();
        //Calculate payroll//
        double payRoll = workHours * payRate;
        //Display result//
        System.out.println("Payroll: " +  payRoll);


    }
}
