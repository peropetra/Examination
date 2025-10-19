/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.modifiedgradingsystem;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class MODIFIEDGRADINGSYSTEM {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] gradeCounts = new int[9]; // Initialize array to store grade counts to 0

        int studentCount = 0;
        while (studentCount < 5) {
            System.out.print("Enter student " + (studentCount + 1) + "'s score (0-100): ");
            int score = scanner.nextInt();

            String grade = "";
            String remark = "";

            if (score >= 80 && score <= 100) {
                grade = "1";
                remark = "Distinction";
                gradeCounts[0]++;
            } else if (score >= 75 && score <= 79) {
                grade = "2";
                remark = "Distinction";
                gradeCounts[1]++;
            } else if (score >= 66 && score <= 74) {
                grade = "3";
                remark = "Credit";
                gradeCounts[2]++;
            } else if (score >= 60 && score <= 65) {
                grade = "4";
                remark = "Credit";
                gradeCounts[3]++;
            } else if (score >= 50 && score <= 59) {
                grade = "5";
                remark = "Credit";
                gradeCounts[4]++;
            } else if (score >= 45 && score <= 49) {
                grade = "6";
                remark = "Credit";
                gradeCounts[5]++;
            } else if (score >= 35 && score <= 44) {
                grade = "7";
                remark = "Pass";
                gradeCounts[6]++;
            } else if (score >= 30 && score <= 34) {
                grade = "8";
                remark = "Pass";
                gradeCounts[7]++;
            } else {
                grade = "9";
                remark = "Fail";
                gradeCounts[8]++;
            }

            System.out.println("Score: " + score);
            System.out.println("Grade: " + grade);
            System.out.println("Remark: " + remark);

            studentCount++;
        }

        System.out.println("\nSummary:");
        for (int i = 0; i < 9; i++) {
            System.out.println("Grade " + (i + 1) + ": " + gradeCounts[i] + " student(s)");
        }

        scanner.close();
    }
}

