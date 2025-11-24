package com.tnsif.anjuga.assignment1.employee;

public class Manager extends Employee {

    private double bonus;

    public Manager() {
    }

    public Manager(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}