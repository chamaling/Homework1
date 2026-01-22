package utils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class SonnetUtilsTest {

    @Test
    public void wordToUnderScoreTest() {
        assertEquals("", SonnetUtils.wordToUnderScore(""));

        assertEquals("_____", SonnetUtils.wordToUnderScore("fudge"));
        assertEquals("____", SonnetUtils.wordToUnderScore("core"));

        // special characters should also be able to be converted (imagine a dot or exclamation)
        assertEquals("_________", SonnetUtils.wordToUnderScore("my_bun.! "));
    }

    @Test
    public void capWordsToLengthTest() {

        // empty edge cases
        assertEquals("", SonnetUtils.capWordsToLength("", 0));
        assertEquals("", SonnetUtils.capWordsToLength("", 1));

        assertEquals("bunny", SonnetUtils.capWordsToLength("bunny", 1));

        // spaces should not affect words
        assertEquals("hopper!>", SonnetUtils.capWordsToLength("hopper!>    ", 1));

        // zero case should be empty
        assertEquals("", SonnetUtils.capWordsToLength("carrot", 0));

        assertEquals("bunny", SonnetUtils.capWordsToLength("bunny  hopper", 1));

        assertEquals("bunny hopper", SonnetUtils.capWordsToLength("bunny hopper  fun", 2));

    }
}
