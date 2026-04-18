package com.fintrack.models;

public class Expense extends Transaction {
    public Expense(String desc, double amt) {
        super(desc, amt);
    }

    @Override
    public String getDetails() {
        return "[EXPENSE] Deducting: " + getDescription() + " | Amount: " + getAmt();
    }
}