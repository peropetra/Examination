

package com.mycompany.opticsfocallength;
import java.util.Scanner;

public class OPTICSFOCALLength {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter object distance (u) in cm: ");
        double u = -scanner.nextDouble(); // Assigning u as negative for a concave mirror

        System.out.print("Enter image distance (v) in cm: ");
        double v = scanner.nextDouble();

        double f = 1 / ((1 / v) + (1 / u));

        System.out.println("Focal length (f): " + f + " cm");

        if (f >= 9.0 && f <= 11.0) {
            System.out.println("The mirror is acceptable.");
        } else {
            System.out.println("The mirror is not acceptable.");
        }

        scanner.close();

    }
}
