import java.util.*;
import java.io.*;

class starter {
    public static void main(String[] args) throws FileNotFoundException {
        File text = new File("./passwords.txt");

        int count = 0;
        try (Scanner numLines = new Scanner(text)) {
            while (numLines.hasNextLine()) {
                numLines.nextLine();
                count++;
            }
        }

        String[] passwords = new String[count];
        try (Scanner sc = new Scanner(text)) {
            int i = 0;
            while (sc.hasNextLine()) {
                passwords[i] = sc.nextLine();
                i++;
            }
        }

        int level1 = 0;
        int level2 = 0;
        int level3 = 0;
        String[] symbols = {"!", "@", "#", "$", "%", "^", "&", "*"};

        for (String password : passwords) {
            boolean longEnough = password.length() >= 8;
            boolean hasSymbol = false;

            for (String symbol : symbols) {
                if (password.contains(symbol)) {
                    hasSymbol = true;
                    break;
                }
            }

            if (longEnough) {
                level1++;
            }
            if (hasSymbol) {
                level2++;
            }
            if (longEnough && hasSymbol) {
                level3++;
            }
        }

        System.out.println("Level 1: " + level1);
        System.out.println("Level 2: " + level2);
        System.out.println("Level 3: " + level3);
    }
}
