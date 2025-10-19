

package com.mycompany.forloop;
import java.util.Scanner;

public class FORLOOP {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
            double interestRate = 0.05;
        
        System.out.println("Enter the numnber of Teachers:");
        int numberOfTeachers =scanner.nextInt();
        
        for(int i=0; i<numberOfTeachers; i++){
            System.out.print("Enter principle amount for Teachers"+(i+1) +":");
            double principal =scanner.nextDouble();
            
            System.out.print("Enter the time period(in years) for Teacher"+ (i+1) + ":");
            int time = scanner.nextInt();
            
            double futureValue= principal*Math.pow(1 +interestRate,time);
            System.out.printf("Future Value for Teacher %d: %.2f%n",(i+1),futureValue);
        }
        scanner.close();
    }
}
