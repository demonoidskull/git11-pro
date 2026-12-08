package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Mini project: a simple bill and tip calculator.
 * Practice variables, input, arithmetic operators and formatted output.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bill & Tip Calculator ===");
        System.out.print("Bill amount (€): ");
        double bill = scanner.nextDouble();

        System.out.print("Tip percentage (%): ");
        double tipPercent = scanner.nextDouble();

        System.out.print("Number of people: ");
        int people = scanner.nextInt();

        double tip = bill * tipPercent / 100;
        double total = bill + tip;
        double perPerson = total / people;

        System.out.printf("\nTip: €%.2f%n", tip);
        System.out.printf("Total bill: €%.2f%n", total);
        System.out.printf("Each person pays: €%.2f%n", perPerson);
        scanner.close();
    }
}