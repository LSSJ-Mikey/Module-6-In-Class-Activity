import java.util.Scanner;

/*
Module 3 In-Class Activity: METHODS PRACTICE
Program: Percentages.java

Goal:
Prompt the user for two double values.
Pass both to computePercent(a, b) which prints:
a is X percent of b.
Then call the method again with reversed values.

Example:
If inputs are 2.0 and 5.0:
2.0 is 40.0 percent of 5.0
5.0 is 250.0 percent of 2.0

Important:
- Handle division by zero (b == 0).
- Format output cleanly (recommend 1-2 decimals).
*/

public class Percentages {

    // computes what percent "first" is of "second" and prints it
    public static void computePercent(double first, double second) {
        // can't divide by zero, so check for that first
        if (second == 0) {
            System.out.println("Cannot calculate percent because " + second + " is zero.");
            return;
        }

        double percent = (first / second) * 100;
        System.out.println(first + " is " + String.format("%.1f", percent) + " percent of " + second);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double first = input.nextDouble();

        System.out.print("Enter second number: ");
        double second = input.nextDouble();

        // run it both ways like the instructions said
        computePercent(first, second);
        computePercent(second, first);

        input.close();
    }
}
