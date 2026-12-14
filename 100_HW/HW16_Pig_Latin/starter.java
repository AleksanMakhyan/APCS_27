import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class starter{
    private static final Pattern WORD = Pattern.compile("[A-Za-z]+(?:['’][A-Za-z]+)*");

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            if (input.hasNextLine()) {
                System.out.println(translate(input.nextLine()));
            }
        }
    }

    public static String translate(String sentence) {
        Matcher words = WORD.matcher(sentence);
        StringBuilder result = new StringBuilder();

        // Replace each word while copying the punctuation and spacing around it.
        while (words.find()) {
            words.appendReplacement(result, translateWord(words.group()));
        }
        words.appendTail(result);
        return result.toString();
    }

    private static String translateWord(String word) {
        if (isVowel(word.charAt(0))) {
            return word + "way";
        }

        int lettersToMove = 1;
        if (word.length() > 1 && Character.isLetter(word.charAt(1)) && !isVowel(word.charAt(1))) {
            lettersToMove = 2;
        }

        boolean capitalized = word.length() > 1
                && Character.isUpperCase(word.charAt(0)) && Character.isLowerCase(word.charAt(1));
        if (capitalized) {
            word = Character.toLowerCase(word.charAt(0)) + word.substring(1);
        }

        String translated = word.substring(lettersToMove) + word.substring(0, lettersToMove) + "ay";
        if (capitalized) {
            return Character.toUpperCase(translated.charAt(0)) + translated.substring(1);
        }
        return translated;
    }

    private static boolean isVowel(char letter) {
        return "aeiou".indexOf(Character.toLowerCase(letter)) >= 0;
    }
}