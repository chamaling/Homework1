import utils.SonnetUtils;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * Used as a physical representation as a game, which starts with its own logic and utilizes SonnetUtils.
 */
public class SonnetGame {

    private String sonnet;

    /**
     * Creates a game given the sonnet that runs for END_COUNT many times.
     * @param sonnet Specific sonnet you want to use to play the game.
     */
    public SonnetGame(String sonnet) {
        if (sonnet.isBlank()) {
            System.out.println("Sonnet must contain words!");
            this.sonnet = "";
            return;
        }

        this.sonnet = sonnet;
    }

    /**
     * Initiates sonnet game.
     * Game runs END_COUNT times where the player is tasked with getting that amount
     * correct or incorrect.
     */
    public void start() {
        System.out.println("Welcome to Prithee, the sonnet game!");
        System.out.println("You are tasked with typing the correct word at the position of this sonnet.");
        System.out.println("Words can also include characters like commas, so watch out for those!");
        int END_COUNT = 3;
        System.out.println("Get at least " + END_COUNT + " right or wrong to finish the game!\n");

        int correctAttempts = 0;
        int incorrectAttempts = 0;
        int round = 1;

        Scanner gameScanner = new Scanner(System.in);

        while (correctAttempts < END_COUNT && incorrectAttempts < END_COUNT) {
            System.out.println("Round " + round + ":");
            System.out.println(correctAttempts + " correct");
            System.out.println(incorrectAttempts + " incorrect");

            String truncatedSonnet = SonnetUtils.capWordsToRandomLength(sonnet);

            // regex helpers to extract last word
            // the last word chosen randomly will serve as the word with the underscores
            // for the player to guess
            String lastWordRegex = "[^\\s]+[^\\s]$";
            Pattern lastWordPattern = Pattern.compile(lastWordRegex);
            Matcher lastMatcher = lastWordPattern.matcher(truncatedSonnet);

            if (lastMatcher.find()) {
                // extract mystery word for player to gues
                String mysteryWord = lastMatcher.group();

                // build mystery sonnet (word with underscores) for player to guess
                String mysterySonnet = truncatedSonnet.replaceAll(lastWordRegex, SonnetUtils.wordToUnderScore(mysteryWord));
                System.out.println("Here is your sonnet:");
                System.out.println(mysterySonnet+"\n\n");
                System.out.println("What comes next?");
                String input = gameScanner.next();

                if (input.equals(mysteryWord)) {
                    System.out.println("Correct, nice job! The word was \"" + mysteryWord + "\"!");
                    correctAttempts++;
                } else {
                    System.out.println("Incorrect, maybe next time. This word was \"" + mysteryWord + "\".");
                    incorrectAttempts++;
                }

            } else {
                System.out.println("Double check your sonnet, it is unable to be correctly parsed!");
                break;
            }
            round++;
        }

        // inform player if won or lost
        if (correctAttempts >= END_COUNT) {
            System.out.println("You completed the game, nice job!");
        } else if (incorrectAttempts >= END_COUNT) {
            System.out.println("Seems this wasn't the one. Try again and I'm sure you can do it!");
        }

    }
}
