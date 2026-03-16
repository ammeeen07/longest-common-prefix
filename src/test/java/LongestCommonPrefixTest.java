import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LongestCommonPrefixTest {

    private final LongestCommonPrefix longestCommonPrefix = new LongestCommonPrefix();

    @Test
    @DisplayName("Should return shared prefix for standard input")
    void shouldReturnSharedPrefixForStandardInput() {
        assertEquals("fl", longestCommonPrefix.longestCommonPrefix(new String[]{"flower", "flow", "flight"}));
    }

    @Test
    @DisplayName("Should return empty string for empty input array")
    void shouldReturnEmptyStringForEmptyInputArray() {
        assertEquals("", longestCommonPrefix.longestCommonPrefix(new String[]{}));
    }

    @Test
    @DisplayName("Should return the only string when array has one element")
    void shouldReturnTheOnlyStringWhenArrayHasOneElement() {
        assertEquals("single", longestCommonPrefix.longestCommonPrefix(new String[]{"single"}));
    }

    @Test
    @DisplayName("Should return empty string when there is no common prefix")
    void shouldReturnEmptyStringWhenThereIsNoCommonPrefix() {
        assertEquals("", longestCommonPrefix.longestCommonPrefix(new String[]{"dog", "racecar", "car"}));
    }

    @Test
    @DisplayName("Should return full string when all strings are identical")
    void shouldReturnFullStringWhenAllStringsAreIdentical() {
        assertEquals("test", longestCommonPrefix.longestCommonPrefix(new String[]{"test", "test", "test"}));
    }

    @Test
    @DisplayName("Should return shortest string when it is the common prefix")
    void shouldReturnShortestStringWhenItIsTheCommonPrefix() {
        assertEquals("pre", longestCommonPrefix.longestCommonPrefix(new String[]{"pre", "prefix", "prelude"}));
    }

    @Test
    @DisplayName("Should return empty string when one string is empty")
    void shouldReturnEmptyStringWhenOneStringIsEmpty() {
        assertEquals("", longestCommonPrefix.longestCommonPrefix(new String[]{"", "b", "c"}));
    }

    @Test
    @DisplayName("Should throw exception for null input array")
    void shouldThrowExceptionForNullInputArray() {
        assertThrows(IllegalArgumentException.class, () -> longestCommonPrefix.longestCommonPrefix(null));
    }

    @Test
    @DisplayName("Should throw exception when array contains null string")
    void shouldThrowExceptionWhenArrayContainsNullString() {
        assertThrows(IllegalArgumentException.class,
                () -> longestCommonPrefix.longestCommonPrefix(new String[]{"flower", null, "flow"}));
    }

    @Test
    @DisplayName("Should handle large common prefix efficiently")
    void shouldHandleLargeCommonPrefixEfficiently() {
        String basePrefix = "a".repeat(10_000);
        String[] input = {
                basePrefix + "xyz",
                basePrefix + "123",
                basePrefix + "suffix"
        };

        assertEquals(basePrefix, longestCommonPrefix.longestCommonPrefix(input));
    }
}
