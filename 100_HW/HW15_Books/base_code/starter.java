/*
 * Author:
 * Date:
 */

import java.util.*;
import java.io.*;

class starter {
    public static void main(String args[]) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the file name of one of the text files in the 'books' folder: (Ex: test.txt)");
        if (!sc.hasNextLine()) {
            return;
        }
        String textFile = sc.nextLine().trim();
        String[] arr = fillArray(textFile);
        System.out.println();

        /*
         * Only main should use Scanner with System.in.
         */
        while (true) {
            System.out.println("What action would you like to take?");
            System.out.println("1. Check text file (file)");
            System.out.println("2. Print the text given (print)");
            System.out.println("3. Print the text backwards (printBack)");
            System.out.println("4. Print a certain number of words (printNum)");
            System.out.println("5. Change the text file (change)");
            System.out.println("6. Check the number of words in a text (check)");
            System.out.println("7. Most common word (common)");
            if (!sc.hasNextLine()) {
                break;
            }
            String choice = sc.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1":
                case "file":
                    System.out.println("Current file: " + textFile);
                    break;
                case "2":
                case "print":
                    printsArray(arr);
                    break;
                case "3":
                case "printBack":
                    printsArrayBack(arr);
                    break;
                case "4":
                case "printNum":
                    System.out.println("How many words would you like to print?");
                    if (!sc.hasNextLine()) {
                        return;
                    }
                    try {
                        printsNumber(arr, Integer.parseInt(sc.nextLine().trim()));
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a whole number and try again.");
                    }
                    break;
                case "5":
                case "change":
                    System.out.println("Enter the new file name:");
                    if (!sc.hasNextLine()) {
                        return;
                    }
                    String newFile = sc.nextLine().trim();
                    try {
                        arr = fillArray(newFile);
                        textFile = newFile;
                        System.out.println("Current file: " + textFile);
                    } catch (FileNotFoundException e) {
                        System.out.println("File not found. Please try again.");
                    }
                    break;
                case "6":
                case "check":
                    System.out.println("Which word would you like to count?");
                    if (!sc.hasNextLine()) {
                        return;
                    }
                    String word = sc.nextLine().trim();
                    int count = checksArray(arr, word);
                    System.out.println("Occurrences of \"" + word + "\": " + count);
                    break;
                case "7":
                case "common":
                    if (arr.length == 0) {
                        System.out.println("This file has no words.");
                    } else {
                        System.out.println("Most common word: " + mostCommon(arr));
                    }
                    break;
                default:
                    System.out.println("Please enter one of the listed choices.");
            }

            System.out.println("----------");
        }
    }

    /* Prints the entire array in order. */
    public static void printsArray(String[] arr) {
        printsNumber(arr, arr.length);
    }

    /* Prints the entire array in reverse order. */
    public static void printsArrayBack(String[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i > 0) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    /* Prints the first num words, or reports that the number is out of range. */
    public static void printsNumber(String[] arr, int num) {
        if (num > arr.length) {
            System.out.println("That number is too large. Please try again.");
            return;
        }
        if (num < 0) {
            System.out.println("Please enter zero or a positive number and try again.");
            return;
        }
        for (int i = 0; i < num; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(arr[i]);
        }
        System.out.println();
    }

    /* Returns the number of exact matches for check. */
    public static int checksArray(String[] arr, String check) {
        int count = 0;
        for (String word : arr) {
            if (word.equals(check)) {
                count++;
            }
        }
        return count;
    }

    /* Returns the most frequent word. Ties go to the word that appears first. */
    public static String mostCommon(String[] arr) {
        Map<String, Integer> counts = new HashMap<>();
        for (String word : arr) {
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }

        String mostFrequent = "";
        int highestCount = 0;
        for (String word : arr) {
            int count = counts.get(word);
            if (count > highestCount) {
                mostFrequent = word;
                highestCount = count;
            }
        }
        return mostFrequent;
    }

    // ---------------------------------------------------------------------------------------
    /*
        The fillArray method returns an array filled of all of the words in a given text file (String).
        Each word is slotted into its own index in the array.
        The array length is the number of words in the text file.
        A precondition is that "String args" must be a valid .txt file stored in the "books" folder.
    */
    public static String[] fillArray(String arg) throws FileNotFoundException {
        File text = new File("./books/" + arg);
        Scanner sc = new Scanner(text);
        int lineNumber = 0;
        while(sc.hasNext()){
            sc.next();
            lineNumber++;
        }

        String[] arr = new String[lineNumber];
        sc = new Scanner(text);
        for(int i = 0; i < lineNumber; i++){
            arr[i] = sc.next();
        }
        return arr;
    }
}
