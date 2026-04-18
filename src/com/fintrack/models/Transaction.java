package com.fintrack.models;
public abstract class Transaction {
    private String desc;
    protected double amt;
    public Transaction(String desc, double amt) {
        this.desc = desc; this.amt = amt;
    }
    public abstract String getDetails();
    public double getAmt() {
        return amt;
    }
    public String getDescription() {
        return desc;
    }
}