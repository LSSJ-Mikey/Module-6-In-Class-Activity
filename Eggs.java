import java.util.Scanner;

/*
Module 3 In-Class Activity: METHODS PRACTICE
Program: Eggs.java

Scenario:
Meadowdale Dairy Farm sells organic brown eggs.
- $3.25 per dozen
- $0.45 per loose egg (not part of a dozen)

The program asks the user how many eggs they ordered, figures out
how many full dozens that is, how many extra "loose" eggs are left
over, and then calculates the total price. Finally it prints out a
sentence explaining everything.
*/

public class Eggs {

    // prices given in the problem
    public static final double PRICE_PER_DOZEN = 3.25;
    public static final double PRICE_PER_LOOSE_EGG = 0.45;

    // figures out how many full dozens are in the order
    public static int calculateDozens(int eggs) {
        int dozens = eggs / 12; // integer division drops the remainder
        return dozens;
    }

    // figures out how many eggs are left over after the dozens
    public static int calculateLooseEggs(int eggs) {
        int loose = eggs % 12; // modulus gives the leftover eggs
        return loose;
    }

    // calculates the total price based on dozens and loose eggs
    public static double calculateTotalCost(int dozens, int looseEggs) {
        double dozenCost = dozens * PRICE_PER_DOZEN;
        double looseCost = looseEggs * PRICE_PER_LOOSE_EGG;
        double total = dozenCost + looseCost;
        return total;
    }

    // puts everything together into one explanation sentence
    public static String buildExplanation(int eggs, int dozens, int looseEggs, double total) {
        String explanation = "You ordered " + eggs + " eggs. That’s " + dozens
                + " dozen at $" + String.format("%.2f", PRICE_PER_DOZEN)
                + " per dozen and " + looseEggs + " loose eggs at $"
                + String.format("%.2f", PRICE_PER_LOOSE_EGG)
                + " each for a total of $" + String.format("%.2f", total) + ".";

        return explanation;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of eggs in the order: ");
        int eggs = input.nextInt();

        // make sure the user didn't enter something invalid
        if (eggs < 0) {
            System.out.println("Error: the number of eggs can't be negative.");
            input.close();
            return;
        }

        // call my methods to do the work
        int dozens = calculateDozens(eggs);
        int looseEggs = calculateLooseEggs(eggs);
        double totalCost = calculateTotalCost(dozens, looseEggs);
        String explanation = buildExplanation(eggs, dozens, looseEggs, totalCost);

        System.out.println(explanation);

        input.close();
    }
}
