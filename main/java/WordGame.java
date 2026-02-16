import java.util.*;

public class WordGame {
  // ANSI color codes
  private static final String RESET = "\u001B[0m";
  private static final String GREEN = "\u001B[32m";
  private static final String YELLOW = "\u001B[33m";
  private static final String SEPARATOR = "-------------------";

  private String[][] board;
  private Scanner scanner;

  // Word lists
  private static final String[] EASY_WORDS = {
      "BIRDS", "ALIGN", "PRINT", "PLANE", "INTEL", "TALES", "BALES",
      "NAMES", "NAILS", "TRIMS", "ALERT", "BEACH", "OFFER", "LEARN",
      "MAGIC", "MAJOR", "OFTEN", "LEAVE", "LEAST", "ORDER", "OTHER"
  };

  private static final String[] MEDIUM_WORDS = {
      "RHYME", "TRILL", "SPEED", "VISIT", "QUEEN", "TITLE", "SUITE",
      "STAFF", "YIELD", "VIRUS", "DRILL", "FUNNY", "FORUM", "ENTRY",
      "DEBUT", "FORTY", "GUESS", "DYING", "JUDGE", "NEWLY", "HAPPY"
  };

  private static final String[] HARD_WORDS = {
      "TACIT", "CATER", "CRIME", "TRITE", "MUMMY", "EPOXY", "KNOLL",
      "SWILL", "SMITE", "FLOUT", "RUDER", "SPIEL", "PIETY", "TROVE",
      "ADIEU", "CHIDE", "LOATH", "QUASH", "QUALM", "FETID", "IDIOM"
  };

  public WordGame() {
    board = new String[6][5];
    scanner = new Scanner(System.in);
    initializeBoard();
  }

  private void initializeBoard() {
    for (int i = 0; i < 6; i++) {
      for (int j = 0; j < 5; j++) {
        board[i][j] = " ";
      }
    }
  }

  private void showBoard() {
    System.out.println(SEPARATOR);
    for (int i = 0; i < 6; i++) {
      System.out.print(" ");
      for (int j = 0; j < 5; j++) {
        System.out.print(board[i][j]);
        if (j < 4) System.out.print(" | ");
      }
      System.out.println();
      System.out.println(SEPARATOR);
    }
  }

  private void showRules() {
    System.out.println("\nRULES:");
    System.out.println(" - You have 6 tries to guess the 5-letter word");
    System.out.println(" - The color of the letter will change to indicate how close your guess was:");
    System.out.println("    - Green = Letter is in the word and in the correct spot");
    System.out.println("    - Yellow = Letter is in the word but in the wrong spot");
    System.out.println("    - White = Letter is not in the word\n");
  }

  private void checkGuess(String guess, int row, String targetWord) {
    for (int i = 0; i < 5; i++) {
      char guessChar = guess.charAt(i);
      char targetChar = targetWord.charAt(i);

      if (guessChar == targetChar) {
        board[row][i] = GREEN + guessChar + RESET;
      } else if (targetWord.indexOf(guessChar) != -1) {
        board[row][i] = YELLOW + guessChar + RESET;
      } else {
        board[row][i] = RESET + guessChar;
      }
    }
  }

  private String getDifficulty() {
    while (true) {
      System.out.print("Pick difficulty (easy/medium/hard): ");
      String difficulty = scanner.nextLine().toLowerCase().trim();

      if (difficulty.equals("easy") || difficulty.equals("medium") || difficulty.equals("hard")) {
        return difficulty;
      }
      System.out.println("Invalid input. Please choose easy, medium, or hard.");
    }
  }

  private String selectWord(String difficulty) {
    Random random = new Random();
    switch (difficulty) {
      case "easy":
        return EASY_WORDS[random.nextInt(EASY_WORDS.length)];
      case "medium":
        return MEDIUM_WORDS[random.nextInt(MEDIUM_WORDS.length)];
      case "hard":
        return HARD_WORDS[random.nextInt(HARD_WORDS.length)];
      default:
        return EASY_WORDS[random.nextInt(EASY_WORDS.length)];
    }
  }

  private String getGuess() {
    while (true) {
      System.out.print("\nWhat's your guess?: ");
      String guess = scanner.nextLine().toUpperCase().trim();

      if (guess.length() == 5 && guess.matches("[A-Z]+")) {
        return guess;
      }
      System.out.println("Invalid guess. Enter a 5-letter word.");
    }
  }

  public boolean playGame() {
    initializeBoard();

    String difficulty = getDifficulty();
    String targetWord = selectWord(difficulty);

    showRules();
    showBoard();

    for (int attempt = 0; attempt < 6; attempt++) {
      String guess = getGuess();
      checkGuess(guess, attempt, targetWord);
      showBoard();

      if (guess.equals(targetWord)) {
        System.out.println("🎉 CONGRATS! You guessed the word: " + targetWord);
        return true;
      }
    }

    System.out.println("😔 Sorry, the word was " + targetWord + ". Better luck next time!");
    return false;
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    WordGame game = new WordGame();

    while (true) {
      game.playGame();
      System.out.print("\nPlay again? (Y/N): ");
      String response = scanner.nextLine().toUpperCase().trim();

      if (!response.equals("Y")) {
        System.out.println("Thanks for playing! Bye!");
        break;
      }
    }

    scanner.close();
  }
}