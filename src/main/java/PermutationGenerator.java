import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * PermutationGenerator - Utility for generating all permutations of strings
 * 
 * Provides both recursive and iterative algorithms to generate all possible
 * arrangements of characters. Supports handling of duplicate permutations.
 * 
 * @author Abdullah Ijaz
 * @version 1.0
 */
public class PermutationGenerator {
    
    private boolean allowDuplicates;
    
    /**
     * Creates a generator that permits duplicate permutations by default
     */
    public PermutationGenerator() {
        this.allowDuplicates = true;
    }
    
    /**
     * Creates a generator with specified duplicate handling policy
     * 
     * @param allowDuplicates whether to permit duplicate permutations
     */
    public PermutationGenerator(boolean allowDuplicates) {
        this.allowDuplicates = allowDuplicates;
    }
    
    /**
     * Generates all character arrangements using a recursive backtracking approach
     * 
     * Time Complexity: O(n! * n) where n is the string length
     * Space Complexity: O(n! * n) for storing all permutations
     * 
     * @param input the string to generate permutations for
     * @return complete list of all possible arrangements
     * @throws IllegalArgumentException if input is null
     */
    public List<String> generateRecursive(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        List<String> allArrangements = new ArrayList<>();
        
        // Base case: empty string returns single empty permutation
        if (input.isEmpty()) {
            allArrangements.add("");
            return allArrangements;
        }
        
        // Convert to char array for efficient swapping
        char[] characters = input.toCharArray();
        buildPermutationsViaBacktracking(characters, 0, allArrangements);
        
        // Remove duplicates if configured
        if (!allowDuplicates) {
            allArrangements = removeDuplicates(allArrangements);
        }
        
        return allArrangements;
    }
    
    /**
     * Recursive helper using backtracking to explore all arrangements
     * 
     * @param characters the character array being permuted
     * @param currentPos current position in the array being fixed
     * @param collector accumulates completed permutations
     */
    private void buildPermutationsViaBacktracking(char[] characters, int currentPos, List<String> collector) {
        // Terminating condition: all positions fixed
        if (currentPos == characters.length - 1) {
            collector.add(new String(characters));
            return;
        }
        
        // Try each remaining character in current position
        for (int nextPos = currentPos; nextPos < characters.length; nextPos++) {
            // Place next character at current position
            swapCharacters(characters, currentPos, nextPos);
            
            // Continue with next position
            buildPermutationsViaBacktracking(characters, currentPos + 1, collector);
            
            // Undo swap to restore original order (backtrack)
            swapCharacters(characters, currentPos, nextPos);
        }
    }
    
    /**
     * Swaps two elements in a character array
     * 
     * @param array the character array
     * @param pos1 first position
     * @param pos2 second position
     */
    private void swapCharacters(char[] array, int pos1, int pos2) {
        char temp = array[pos1];
        array[pos1] = array[pos2];
        array[pos2] = temp;
    }
    
    /**
     * Generates all permutations using an iterative insertion-based method
     * 
     * Time Complexity: O(n! * n^2) where n is the string length
     * Space Complexity: O(n! * n) for storing intermediate and final results
     * 
     * @param input the string to generate permutations for
     * @return complete list of all possible arrangements
     * @throws IllegalArgumentException if input is null
     */
    public List<String> generateIterative(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        List<String> arrangements = new ArrayList<>();
        
        // Base case handling
        if (input.isEmpty()) {
            arrangements.add("");
            return arrangements;
        }
        
        // Start with single character
        arrangements.add(String.valueOf(input.charAt(0)));
        
        // Add each new character to all existing permutations
        for (int charIndex = 1; charIndex < input.length(); charIndex++) {
            char nextChar = input.charAt(charIndex);
            List<String> expandedArrangements = new ArrayList<>();
            
            // For each existing permutation
            for (String existing : arrangements) {
                // Insert new character at every possible position
                for (int insertPos = 0; insertPos <= existing.length(); insertPos++) {
                    String before = existing.substring(0, insertPos);
                    String after = existing.substring(insertPos);
                    expandedArrangements.add(before + nextChar + after);
                }
            }
            
            arrangements = expandedArrangements;
        }
        
        // Filter duplicates if needed
        if (!allowDuplicates) {
            arrangements = removeDuplicates(arrangements);
        }
        
        return arrangements;
    }
    
    /**
     * Removes duplicate entries from a list while preserving order
     * 
     * @param data the list potentially containing duplicates
     * @return list containing only unique elements
     */
    private List<String> removeDuplicates(List<String> data) {
        Set<String> encountered = new HashSet<>();
        List<String> unique = new ArrayList<>();
        
        for (String item : data) {
            if (!encountered.contains(item)) {
                encountered.add(item);
                unique.add(item);
            }
        }
        
        return unique;
    }
    
    /**
     * Configures duplicate handling behavior
     * 
     * @param allowDuplicates true to keep duplicates, false to filter them
     */
    public void setDuplicateHandling(boolean allowDuplicates) {
        this.allowDuplicates = allowDuplicates;
    }
    
    /**
     * Checks if duplicate permutations are currently permitted
     * 
     * @return true if duplicates are allowed, false otherwise
     */
    public boolean allowsDuplicates() {
        return allowDuplicates;
    }
    
    /**
     * Performs a benchmark comparison between recursive and iterative methods
     * 
     * @param input the string to test with
     * @return formatted report comparing both approaches
     */
    public String benchmarkBothMethods(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        StringBuilder report = new StringBuilder();
        report.append("Algorithm Benchmark Results\n");
        report.append("Input: \"").append(input).append("\"\n");
        report.append("=".repeat(50)).append("\n\n");
        
        // Benchmark recursive approach
        long beginTime = System.nanoTime();
        List<String> recursiveOutput = generateRecursive(input);
        long recursiveDuration = System.nanoTime() - beginTime;
        
        // Benchmark iterative approach
        beginTime = System.nanoTime();
        List<String> iterativeOutput = generateIterative(input);
        long iterativeDuration = System.nanoTime() - beginTime;
        
        report.append("Recursive Algorithm:\n");
        report.append("  Duration: ").append(recursiveDuration / 1_000_000.0).append(" ms\n");
        report.append("  Total arrangements: ").append(recursiveOutput.size()).append("\n\n");
        
        report.append("Iterative Algorithm:\n");
        report.append("  Duration: ").append(iterativeDuration / 1_000_000.0).append(" ms\n");
        report.append("  Total arrangements: ").append(iterativeOutput.size()).append("\n\n");
        
        report.append("Analysis:\n");
        if (recursiveDuration < iterativeDuration) {
            report.append("  Recursive is faster\n");
            report.append("  Performance advantage: ");
            report.append(String.format("%.2f", (double)iterativeDuration / recursiveDuration)).append("x\n");
        } else {
            report.append("  Iterative is faster\n");
            report.append("  Performance advantage: ");
            report.append(String.format("%.2f", (double)recursiveDuration / iterativeDuration)).append("x\n");
        }
        
        return report.toString();
    }
}

