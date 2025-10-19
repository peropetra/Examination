

package com.mycompany.billingsystem;


public class BillingSystem {

    public static void main(String[] args) {
        double airtime = 10000;
        double deduction = airtime * 0.10;
        
        airtime -= deduction;

        int callDuration = 5; 
        int callDurationInSeconds = callDuration * 60;
        int callCost = callDurationInSeconds * 200;

        if (callCost > airtime) {
            System.out.println("Insufficient balance. Call terminated.");
            airtime = 0;
        } else {
            airtime -= callCost;
        }

        System.out.println("Your balance is: UGX " + airtime);
    }
}

