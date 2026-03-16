/**
 * Utility class for finding the longest common prefix across a string array.
 */
public class LongestCommonPrefix {

    /**
     * Returns the longest common prefix shared by all strings in the input array.
     *
     * @param strs the input array of strings
     * @return the longest common prefix, or an empty string if none exists
     * @throws IllegalArgumentException if the array or any element is {@code null}
     */
    public String longestCommonPrefix(String[] strs) {
        validateInput(strs);

        if (strs.length == 0) {
            return "";
        }

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }

        return prefix;
    }

    private static void validateInput(String[] strs) {
        if (strs == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }

        for (String str : strs) {
            if (str == null) {
                throw new IllegalArgumentException("Input array must not contain null strings.");
            }
        }
    }
}
