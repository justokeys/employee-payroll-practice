package com.pluralsight;
import java.util.*;

public class EmployeePayrollEngine {
    public static Scanner thescanner = new Scanner(System.in);

    public static void main(String[] args) {
       String uInput = getUserInput();

       String[] inputList = uInput.split("[:|]");



        System.out.println(inputList[3]);

    }


    public static String getUserInput(){
        System.out.println("****--Amcon-Systems--****");
        System.out.println("   ---Employee Input---");
        System.out.println();

        System.out.println("Full name ---> ");
        String name = thescanner.nextLine();

        System.out.println("HoursWorked ---> ");
        String hours = thescanner.nextLine();

        System.out.println("PayRate ---> ");
        String payRate = thescanner.nextLine();

        System.out.println("DepartmentCode ---> ");
        String depCode = thescanner.nextLine();

        return String.format("%s|%s:%s|%s",name, hours, payRate, depCode);

    }
}
