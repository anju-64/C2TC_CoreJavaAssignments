package com.tnsif.assignment5;

public class TicketBooking {

    private String stageEvent;
    private String customer;
    private Integer noOfSeats;

    // Default constructor
    public TicketBooking() {}

    // Parameterized constructor
    public TicketBooking(String stageEvent, String customer, Integer noOfSeats) {
        this.stageEvent = stageEvent;
        this.customer = customer;
        this.noOfSeats = noOfSeats;
    }

    // Getters and Setters
    public String getStageEvent() {
        return stageEvent;
    }

    public void setStageEvent(String stageEvent) {
        this.stageEvent = stageEvent;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public Integer getNoOfSeats() {
        return noOfSeats;
    }

    public void setNoOfSeats(Integer noOfSeats) {
        this.noOfSeats = noOfSeats;
    }

    // Overloaded methods

    // 1. Cash payment
    public void makePayment(Double amount) {
        System.out.println("Amount " + String.format("%.1f", amount) + " paid in cash");
    }

    // 2. Wallet payment
    public void makePayment(String walletNumber, Double amount) {
        System.out.println("Amount " + String.format("%.1f", amount)
                + " paid using wallet number " + walletNumber);
    }

    // 3. Credit card payment
    public void makePayment(String creditCard, String ccv, String name, Double amount) {
        System.out.println("Holder name:" + name);
        System.out.println("Amount " + String.format("%.1f", amount)
                + " paid using " + creditCard + " card");
        System.out.println("CCV:" + ccv);
    }
}