import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * StringPermutations - A utility class for generating string permutations
 * 
 * This class provides methods to generate all permutations of a given string
 * using both recursive and iterative algorithms. It supports options for
 * handling duplicate permutations.
 * 
 * @author Abdullah Ijaz
 * @version 1.0
 */
public class StringPermutations {
    
    private boolean allowDuplicates;
    
    /**
     * Default constructor - creates a StringPermutations instance that allows duplicates
     */
    public StringPermutations() {
        this.allowDuplicates = true;
    }
    
    /**
     * Constructor with duplicate handling option
     * 
     * @param allowDuplicates true to allow duplicate permutations, false to exclude them
     */
    public StringPermutations(boolean allowDuplicates) {
        this.allowDuplicates = allowDuplicates;
    }
    
    /**
     * Generates all permutations of a given string using a recursive algorithm
     * 
     * Time Complexity: O(n! * n) where n is the length of the string
     * - n! permutations are generated
     * - Each permutation requires n characters to be placed
     * 
     * @param str the input string to permute
     * @return a list of all unique permutations of the string
     * @throws IllegalArgumentException if the input string is null
     */
    public List<String> generatePermutationsRecursive(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        List<String> result = new ArrayList<>();
        
        // Handle base case
        if (str.isEmpty()) {
            result.add("");
            return result;
        }
        
        // Generate all permutations using recursive swap approach
        char[] chars = str.toCharArray();
        generatePermutationsRecursiveHelper(chars, 0, result);
        
        // If duplicates are not allowed, filter them
        if (!allowDuplicates) {
            result = filterDuplicates(result);
        }
        
        return result;
    }
    
    /**
     * Recursive helper method to generate permutations by swapping characters
     * 
     * @param chars the character array
     * @param index the current index being processed
     * @param result the list to store permutations
     */
    private void generatePermutationsRecursiveHelper(char[] chars, int index, List<String> result) {
        // Base case: if we've processed all characters, add current permutation
        if (index == chars.length - 1) {
            result.add(new String(chars));
            return;
        }
        
        // Recursive case: swap current character with each remaining character
        for (int i = index; i < chars.length; i++) {
            // Swap characters at index and i
            swap(chars, index, i);
            
            // Recursively generate permutations for remaining characters
            generatePermutationsRecursiveHelper(chars, index + 1, result);
            
            // Backtrack: restore original order
            swap(chars, index, i);
        }
    }
    
    /**
     * Helper method to swap two characters in an array
     * 
     * @param chars the character array
     * @param i first index
     * @param j second index
     */
    private void swap(char[] chars, int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }
    
    /**
     * Generates all permutations of a given string using an iterative algorithm
     * 
     * Time Complexity: O(n! * n^2) where n is the length of the string
     * - Similar to recursive but with more overhead due to array copying
     * 
     * @param str the input string to permute
     * @return a list of all unique permutations of the string
     * @throws IllegalArgumentException if the input string is null
     */
    public List<String> generatePermutationsIterative(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        List<String> result = new ArrayList<>();
        
        // Base case
        if (str.isEmpty()) {
            result.add("");
            return result;
        }
        
        // Start with first character
        result.add(String.valueOf(str.charAt(0)));
        
        // Insert each subsequent character into all possible positions
        for (int i = 1; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            List<String> newPermutations = new ArrayList<>();
            
            // For each existing permutation
            for (String perm : result) {
                // Insert current character at all possible positions
                for (int j = 0; j <= perm.length(); j++) {
                    newPermutations.add(perm.substring(0, j) + currentChar + perm.substring(j));
                }
            }
            
            result = newPermutations;
        }
        
        // If duplicates are not allowed, filter them
        if (!allowDuplicates) {
            result = filterDuplicates(result);
        }
        
        return result;
    }
    
    /**
     * Filters duplicate strings from a list
     * 
     * @param list the list of strings
     * @return a new list with unique strings
     */
    private List<String> filterDuplicates(List<String> list) {
        Set<String> seen = new HashSet<>();
        List<String> unique = new ArrayList<>();
        
        for (String str : list) {
            if (!seen.contains(str)) {
                seen.add(str);
                unique.add(str);
            }
        }
        
        return unique;
    }
    
    /**
     * Sets whether duplicate permutations should be allowed
     * 
     * @param allowDuplicates true to allow duplicate permutations, false to exclude them
     */
    public void setAllowDuplicates(boolean allowDuplicates) {
        this.allowDuplicates = allowDuplicates;
    }
    
    /**
     * Gets the current duplicate handling setting
     * 
     * @return true if duplicates are allowed, false otherwise
     */
    public boolean isAllowDuplicates() {
        return allowDuplicates;
    }
    
    /**
     * Compares the performance of recursive and iterative algorithms
     * 
     * @param str the input string
     * @return a string containing comparison results
     */
    public String comparePerformance(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Performance Comparison for string: \"").append(str).append("\"\n");
        sb.append("==================================================\n\n");
        
        // Measure recursive performance
        long startTime = System.nanoTime();
        List<String> recursiveResults = generatePermutationsRecursive(str);
        long recursiveTime = System.nanoTime() - startTime;
        
        // Measure iterative performance
        startTime = System.nanoTime();
        List<String> iterativeResults = generatePermutationsIterative(str);
        long iterativeTime = System.nanoTime() - startTime;
        
        sb.append("Recursive Method:\n");
        sb.append("  Time: ").append(recursiveTime / 1_000_000.0).append(" ms\n");
        sb.append("  Permutations: ").append(recursiveResults.size()).append("\n\n");
        
        sb.append("Iterative Method:\n");
        sb.append("  Time: ").append(iterativeTime / 1_000_000.0).append(" ms\n");
        sb.append("  Permutations: ").append(iterativeResults.size()).append("\n\n");
        
        sb.append("Conclusion:\n");
        if (recursiveTime < iterativeTime) {
            sb.append("  Recursive method is faster\n");
            sb.append("  Speedup: ").append(String.format("%.2f", (double)iterativeTime / recursiveTime)).append("x\n");
        } else {
            sb.append("  Iterative method is faster\n");
            sb.append("  Speedup: ").append(String.format("%.2f", (double)recursiveTime / iterativeTime)).append("x\n");
        }
        
        return sb.toString();
    }
}

