package com.tnsif.anjuga.assignment1.utilities;

import com.tnsif.anjuga.assignment1.employee.Developer;
import com.tnsif.anjuga.assignment1.employee.Employee;
import com.tnsif.anjuga.assignment1.employee.Manager;

public class EmployeeUtilities {

    public void printEmployeeDetails(Employee emp) {
        System.out.println("Name: " + emp.getName());
        System.out.println("ID: " + emp.getEmployeeId());
        System.out.println("Salary: " + emp.getSalary());
    }

    public void printManagerDetails(Manager manager) {
        printEmployeeDetails(manager);
        System.out.println("Bonus: " + manager.getBonus());
    }

    public void printDeveloperDetails(Developer developer) {
        printEmployeeDetails(developer);
        System.out.println("Programming Language: " + developer.getProgrammingLanguage());
    }
}