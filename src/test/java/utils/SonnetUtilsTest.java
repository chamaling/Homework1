package utils;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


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
    public void splitWordsToLengthTest() {
        assertEquals("bunny", SonnetUtils.splitWordsToLength("bunny", 1));

        // spaces should not affect words
        assertEquals("hopper", SonnetUtils.splitWordsToLength("hopper    ", 1));

        // zero case should be empty
        assertEquals("", SonnetUtils.splitWordsToLength("carrot", 0));

        assertEquals("bunny", SonnetUtils.splitWordsToLength("bunny  hopper", 1));

        assertEquals("bunny hopper fun", SonnetUtils.splitWordsToLength("bunny hopper", 2));

    }
}
