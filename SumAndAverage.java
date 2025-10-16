// SumAndAverage.java

import java.util.Scanner;

public class SumAndAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many numbers will you enter? ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        int sum = 0;

        // Input loop
        for (int i = 0; i < size; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            sum += numbers[i];
        }

        // Calculate average
        double average = (size > 0) ? (double) sum / size : 0;

        // Output results
        System.out.println("Sum of numbers: " + sum);
        System.out.println("Average of numbers: " + average);

        scanner.close();
    }
}
