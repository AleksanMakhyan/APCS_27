/*
 * Author:
 * Date:
 * Collaborator(s):
 */

import java.util.*;
import pkg.*;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter a difficulty level: 1, 2, or 3");

        if (!sc.hasNextInt()) {
            System.out.println("Wrong number, try again.");
            return;
        }

        int diff = sc.nextInt();
        sc.nextLine();

        if (diff < 1 || diff > 3) {
            System.out.println("Wrong number, try again.");
            return;
        }

        int round = 1;
        boolean playing = true;

        while (playing) {
            String[] words = new String[round];
            String[] textColors = new String[round];
            String[] backgrounds = new String[round];

            System.out.println("\nRound " + round);

            if (diff == 1) {
                System.out.println("Memorize the words!");
            } else if (diff == 2) {
                System.out.println("Memorize the words and text colors!");
            } else {
                System.out.println(
                    "Memorize the words, text colors, and background colors!"
                );
            }

            // Create a new random sequence each round.
            for (int i = 0; i < round; i++) {
                words[i] = getColorWord();
                textColors[i] = getColorWord();
                backgrounds[i] = getColorWord();

                // Keep the text and background colors different.
                while (backgrounds[i].equals(textColors[i])) {
                    backgrounds[i] = getColorWord();
                }

                if (diff == 1) {
                    Colors.print(words[i] + "  ");
                } else if (diff == 2) {
                    Colors.print(
                        words[i] + "  ",
                        "BRIGHT_" + textColors[i]
                    );
                } else {
                    Colors.print(
                        " " + words[i] + " ",
                        "BRIGHT_" + textColors[i],
                        "BG_" + backgrounds[i]
                    );
                    Colors.print("  ");
                }
            }

            System.out.println("\nYou have 5 seconds!");
            delay(5);

            // Move the sequence off the screen.
            for (int i = 0; i < 60; i++) {
                System.out.println();
            }

            // Randomly choose what the player must repeat.
            int question = (int) (Math.random() * diff);
            String[] correct = words;
            String category = "words";

            if (question == 1) {
                correct = textColors;
                category = "text colors";
            } else if (question == 2) {
                correct = backgrounds;
                category = "background colors";
            }

            System.out.println(
                "Enter the " + category + " in order, one per line."
            );

            boolean allCorrect = true;

            // Collect every answer before announcing the result.
            for (int i = 0; i < round; i++) {
                System.out.print("Answer " + (i + 1) + ": ");

                if (!sc.hasNextLine()) {
                    System.out.println("\nInput ended. Game stopped.");
                    return;
                }

                String answer = sc.nextLine().trim();

                if (!answer.equalsIgnoreCase(correct[i])) {
                    allCorrect = false;
                }
            }

            if (allCorrect) {
                System.out.println(
                    "Correct! Next round adds one more word."
                );
                round++;
            } else {
                System.out.println(
                    "Game over! The correct " + category + " were:"
                );
                printArray(correct);
                System.out.println("Rounds completed: " + (round - 1));
                playing = false;
            }
        }

        sc.close();
    }

    public static void printArray(String[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static String getColorWord() {
        int rand = (int) (Math.random() * 5);

        switch (rand) {
            case 0:
                return "Purple";
            case 1:
                return "Red";
            case 2:
                return "Green";
            case 3:
                return "Yellow";
            case 4:
                return "Blue";
            default:
                return "White";
        }
    }

    public static void delay(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print((count - i) + " ");
            System.out.flush();

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}