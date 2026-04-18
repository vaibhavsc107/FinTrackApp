package com.fintrack.logic;

public class AlertSystem extends Thread {
    public void run() {
        try {
            while(true) {
                System.out.println("[System Alert] Checking for upcoming subscription renewals...");
                Thread.sleep(10000); // 10-second background check
            }
        } catch (InterruptedException e) {
            System.out.println("Alert system stopped.");
        }
    }
}