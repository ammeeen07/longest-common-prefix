# Longest Common Prefix (Java)

## Problem Description
Given an array of strings `strs`, return the longest common prefix shared by all strings.

If there is no common prefix, return an empty string `""`.

Method signature:

```java
public String longestCommonPrefix(String[] strs)
```

## Example Input / Output
**Example**

**Input:** `["flower", "flow", "flight"]`  
**Output:** `"fl"`

## Approach Explanation (Prefix Reduction Technique)
Start by treating the first string as the current prefix.  
Then compare it against each remaining string.

If a string does not start with the current prefix, shrink the prefix by removing its last character and try again.  
Keep reducing until the prefix matches the start of the current string or becomes empty.

The key idea is simple: the prefix can only stay the same or get shorter as more strings are checked.

## Algorithm Steps
1. If the input array is empty, return `""`.
2. Initialize `prefix` with the first string in the array.
3. Iterate through the remaining strings.
4. While the current string does not start with `prefix`, remove the last character from `prefix`.
5. If `prefix` becomes empty, return `""`.
6. After processing all strings, return `prefix`.

## Code Implementation
```java
public String longestCommonPrefix(String[] strs) {
    if (strs == null || strs.length == 0) {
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
```

## Time & Space Complexity
- **Time Complexity:** `O(S)`, where `S` is the total number of characters across all strings.
- **Space Complexity:** `O(1)`

## Edge Cases Considered
- Empty array -> return `""`
- Array with one string -> return that string
- No common prefix -> return `""`
- All strings identical -> return the full string
- One string is fully contained at the start of others -> return the shortest matching prefix
- Strings containing empty values -> common prefix may become `""`

## Follow-up Discussion
### How would you solve this using sorting?
Sort the array lexicographically, then compare only the first and last strings.  
Their common prefix will also be the common prefix of the full array because sorting places the most different strings at the ends.

### How would you solve it using a Trie?
Insert all strings into a Trie and walk down from the root while:
- there is exactly one child
- the current node is not the end of a word

The collected characters form the longest common prefix.

### What if the array contains only one string?
Return that string directly because it is trivially the longest common prefix.

### What if strings are extremely large?
Prefer approaches that avoid unnecessary substring creation or repeated rescanning.  
A character-by-character horizontal scan or index-based comparison can reduce overhead when strings are very large.

## How to Build and Run (Maven Commands)
Use standard Maven commands from the project root:

```bash
mvn clean compile
mvn test
```

If an executable entry point is added later, it can be run with:

```bash
mvn exec:java -Dexec.mainClass="com.example.App"
```

## Project Structure Overview
Typical Maven layout:

```text
longest-common-prefix/
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       └── ... (solution classes)
    └── test
        └── java
            └── ... (unit tests)
```
