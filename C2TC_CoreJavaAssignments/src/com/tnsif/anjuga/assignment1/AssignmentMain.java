package com.tnsif.anjuga.assignment1;

import com.tnsif.anjuga.assignment1.employee.Developer;
import com.tnsif.anjuga.assignment1.employee.Manager;
import com.tnsif.anjuga.assignment1.utilities.EmployeeUtilities;

public class AssignmentMain {

    public static void main(String[] args) {

        Manager manager = new Manager("Bhuvana", 101, 75000, 5000);
        Developer developer = new Developer("Anju", 202, 65000, "Java");

        EmployeeUtilities util = new EmployeeUtilities();

        System.out.println("=== Manager Details ===");
        util.printManagerDetails(manager);

        System.out.println("\n=== Developer Details ===");
        util.printDeveloperDetails(developer);
    }
}