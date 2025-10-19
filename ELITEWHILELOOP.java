package com.mycompany.ELITEWHILELOOP;
import java.util.Scanner;

public class ELITEWHILELOOP {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double interestRate = 0.05;

        System.out.print("Enter the number of teachers: ");
        int numberOfTeachers = scanner.nextInt();
        int i = 0;

        while (i < numberOfTeachers) {
            System.out.print("Enter principal amount for Teacher " + (i + 1) + ": ");
            double principal = scanner.nextDouble();

            System.out.print("Enter the time period (in years) for Teacher " + (i + 1) + ": ");
            int time = scanner.nextInt();

            double futureValue = principal * Math.pow(1 + interestRate, time);
            System.out.printf("Future Value for Teacher %d: %.2f%n", (i + 1), futureValue);

            i++;
        }

        scanner.close();
       }
    }