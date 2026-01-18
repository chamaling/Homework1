package utils;

public class SonnetUtils {
    public static String wordToUnderScore(String word) {
        /**
         * Converts a word (string of characters) to a set of underscores
         * @param word the specific word to be converted into underscores
         * @return A string represented as all of the characters of a word into underscores
         */

        // searches for any character
        String regex = ".";
        return word.replaceAll(regex, "_");
    }
    public static String splitWordsToLength(String words, int length) {
        /**
         * Caps a portion of words to a specific length
         * @param words The string of words to be "capped"
         * @param length The maximum size of the words
         * @returns new string of words where the amount of words is the length
         */
        return "";

    }
}
