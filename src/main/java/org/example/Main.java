package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GradeCalculator calculator = new GradeCalculator();
        List<Integer> scores = new ArrayList<>();

        System.out.println("=== Grade Calculator ===");
        System.out.print("How many subjects do you have? ");
        int count = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < count; i++) {
            System.out.print("Subject name: ");
            String subject = scanner.nextLine();

            int score = readScore(scanner);
            scores.add(score);

            String result = calculator.isPassed(score) ? "passed" : "failed";
            System.out.println(subject + ": " + calculator.getLetter(score) + " (" + result + ")");
        }

        double average = calculator.getAverage(scores);
        System.out.printf("Average score: %.2f%n", average);
        System.out.println("Average grade: " + calculator.getLetter((int) Math.round(average)));
    }

    private static int readScore(Scanner scanner) {
        while (true) {
            System.out.print("Score (0-100): ");
            try {
                int score = Integer.parseInt(scanner.nextLine());
                if (score >= 0 && score <= 100) {
                    return score;
                }
                System.out.println("Score must be between 0 and 100!");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number!");
            }
        }
    }
}
