package utils;

/*
Sources:
GeeksForGeeks Java Regular Expressions
 */

import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * Contains complex functions to facilitate a SonnetGame. (sonnet truncation, word conversion to underscores for guessing, etc.)
 */
public class SonnetUtils {

    /**
     * Converts a word (string of characters) to a set of underscores.
     * @param word the specific word to be converted into underscores.
     * @return A string represented as all the characters of a word into underscores.
     */
    public static String wordToUnderScore(String word) {

        // searches for any character
        String regex = ".";
        return word.replaceAll(regex, "_");
    }

    /**
     * Caps a portion of words to a random length using capWordsToLength().
     * @param words The string of words to be "capped" or limited.
     * @return New string of words that is randomly limited to a certain length.
     */
    public static String capWordsToRandomLength(String words) {
        if (words.isBlank()) return "";

        // split by whitespaces
        String[] wordArray = words.split("[\\s]+");
        int randomLength = (int) (Math.random() * (wordArray.length)) + 1;
        return capWordsToLength(words, randomLength);
    }

    /**
     * Caps a portion of words to a specific length.
     * @param words The string of words to be "capped" or limited.
     * @param length The maximum number of words.
     * @return New string of words where the amount of words is limited to the length.
     */
     static String capWordsToLength(String words, int length) {

        if (length <= 0) return "";

        // match non-whitespace characters
        Pattern wordPattern = Pattern.compile("[^\\s]+");

        Matcher wordMatcher = wordPattern.matcher(words);

        // keep matching words until the nth word is reach (the new length of the word sequence)
        int counter = 0;
        while (counter < length) {
            boolean matchFound = wordMatcher.find();
            if (!matchFound) break;
            counter++;
        }

        if (counter == 0) return "";

        return words.substring(0, wordMatcher.end());
    }
}
