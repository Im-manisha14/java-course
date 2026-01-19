import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileNotFoundException;

public class HangmanGame {
    public static void main(String[] args) {

        String filePath = "words.txt";
        ArrayList<String> words = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                words.add(line.trim().toLowerCase());
            }
        }
        catch (FileNotFoundException e) {   
            System.out.println("File not found: " + e.getMessage());
            return;
        }
        catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        Random rc = new Random();
        String word = words.get(rc.nextInt(words.size()));  

        Scanner sc = new Scanner(System.in);
        ArrayList<Character> guessedLetters = new ArrayList<>();
        int wrongGuesses = 0;

        for (int i = 0; i < word.length(); i++) {
            guessedLetters.add('_');
        }

        System.out.println("Welcome to Hangman!");

        while (wrongGuesses < 6) {
            System.out.println(getHangmanArt(wrongGuesses));

            for (char c : guessedLetters) {
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.print("Guess a letter: ");
            char guess = sc.next().toLowerCase().charAt(0);

            if (word.indexOf(guess) >= 0) {
                System.out.println("Correct guess!\n");
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) {
                        guessedLetters.set(i, word.charAt(i));
                    }
                }

                if (!guessedLetters.contains('_')) {
                    System.out.println(getHangmanArt(wrongGuesses));
                    System.out.println("YOU WIN!");
                    System.out.println("The word was: " + word);
                    break;
                }
            } else {
                wrongGuesses++;
                System.out.println("Wrong guess!\n");
            }
        }

        if (guessedLetters.contains('_')) {
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.println("Game Over! The correct word was: " + word);
        }

        sc.close();
    }

    static String getHangmanArt(int wrongGuesses) {
        return switch (wrongGuesses) {
            case 0 -> """
            """;
            case 1 -> """
             o
            """;
            case 2 -> """
             o
             |
            """;
            case 3 -> """
             o
            /|
            """;
            case 4 -> """
             o
            /|\\
            """;
            case 5 -> """
             o
            /|\\
            / 
            """;
            case 6 -> """
             o
            /|\\
            / \\
            """;
            default -> "";
        };
    }
}
