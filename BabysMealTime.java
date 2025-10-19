

package com.mycompany.babysmealtime;

public class BabysMealTime {

    public static void main(String[] args) {
        
        int porridgeInterval = 45;
        int milkInterval = 30;

        
        double porridgeAmount = 2; 
        double milkAmount = 2;
        
        double cupSize = 0.5; 

        int porridgeFeeds = (int) Math.ceil(porridgeAmount / cupSize);
        int milkFeeds = (int) Math.ceil(milkAmount / cupSize);

    
        int totalPorridgeTime = porridgeFeeds * porridgeInterval;
        int totalMilkTime = milkFeeds * milkInterval;

        
        int totalTime = Math.max(totalPorridgeTime, totalMilkTime);

        System.out.println("Total time to finish both porridge and milk: " + totalTime + " minutes");
    }
}
       
