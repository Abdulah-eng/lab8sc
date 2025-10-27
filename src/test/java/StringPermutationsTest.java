import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * JUnit test cases for StringPermutations class
 * 
 * Tests cover:
 * - Base cases (empty string, single character)
 * - Recursive cases (multiple characters)
 * - Edge cases (null input, duplicate characters)
 * - Enhancements (duplicate handling, iterative comparison)
 * 
 * @author Abdullah Ijaz
 * @version 1.0
 */
public class StringPermutationsTest {
    
    private StringPermutations permGen;
    
    /**
     * Sets up test fixtures before each test
     */
    @BeforeEach
    void setUp() {
        permGen = new StringPermutations();
    }
    
    /**
     * Test 1: Generate permutations of empty string (base case)
     */
    @Test
    void testEmptyString() {
        List<String> result = permGen.generatePermutationsRecursive("");
        
        assertEquals(1, result.size(), "Empty string should have one permutation");
        assertEquals("", result.get(0), "Permutation should be empty string");
    }
    
    /**
     * Test 2: Generate permutations of single character (base case)
     */
    @Test
    void testSingleCharacter() {
        List<String> result = permGen.generatePermutationsRecursive("a");
        
        assertEquals(1, result.size(), "Single character should have one permutation");
        assertEquals("a", result.get(0), "Permutation should be 'a'");
    }
    
    /**
     * Test 3: Generate permutations of "ab" (simple recursive case)
     */
    @Test
    void testTwoCharacters() {
        List<String> result = permGen.generatePermutationsRecursive("ab");
        
        assertEquals(2, result.size(), "Two characters should have 2 permutations");
        assertTrue(result.contains("ab"), "Should contain 'ab'");
        assertTrue(result.contains("ba"), "Should contain 'ba'");
    }
    
    /**
     * Test 4: Generate permutations of "abc" (standard case with 3! permutations)
     */
    @Test
    void testThreeCharacters() {
        List<String> result = permGen.generatePermutationsRecursive("abc");
        
        assertEquals(6, result.size(), "Three characters should have 6 permutations");
        assertTrue(result.contains("abc"), "Should contain 'abc'");
        assertTrue(result.contains("acb"), "Should contain 'acb'");
        assertTrue(result.contains("bac"), "Should contain 'bac'");
        assertTrue(result.contains("bca"), "Should contain 'bca'");
        assertTrue(result.contains("cab"), "Should contain 'cab'");
        assertTrue(result.contains("cba"), "Should contain 'cba'");
    }
    
    /**
     * Test 5: Generate permutations with duplicate characters (allowing duplicates)
     */
    @Test
    void testDuplicateCharactersWithDuplicatesAllowed() {
        permGen.setAllowDuplicates(true);
        List<String> result = permGen.generatePermutationsRecursive("aab");
        
        assertTrue(result.size() >= 3, "Should generate at least 3 permutations");
        assertTrue(result.contains("aab"), "Should contain 'aab'");
        assertTrue(result.contains("aba"), "Should contain 'aba'");
        assertTrue(result.contains("baa"), "Should contain 'baa'");
    }
    
    /**
     * Test 6: Generate permutations with duplicate characters (excluding duplicates)
     */
    @Test
    void testDuplicateCharactersExcludingDuplicates() {
        permGen.setAllowDuplicates(false);
        List<String> result = permGen.generatePermutationsRecursive("aab");
        
        assertEquals(3, result.size(), "Should have exactly 3 unique permutations");
        
        // Verify all unique
        long uniqueCount = result.stream().distinct().count();
        assertEquals(3, uniqueCount, "All permutations should be unique");
        
        assertTrue(result.contains("aab"));
        assertTrue(result.contains("aba"));
        assertTrue(result.contains("baa"));
    }
    
    /**
     * Test 7: Null input should throw exception (edge case)
     */
    @Test
    void testNullInput() {
        assertThrows(IllegalArgumentException.class, () -> {
            permGen.generatePermutationsRecursive(null);
        }, "Should throw IllegalArgumentException for null input");
    }
    
    /**
     * Test 8: Verify all permutations are unique for string with unique characters
     */
    @Test
    void testAllPermutationsUnique() {
        List<String> result = permGen.generatePermutationsRecursive("abcd");
        
        assertEquals(24, result.size(), "Four characters should have 24 permutations");
        
        long uniqueCount = result.stream().distinct().count();
        assertEquals(24, uniqueCount, "All permutations should be unique");
    }
    
    /**
     * Test 9: Iterative algorithm - empty string (base case)
     */
    @Test
    void testIterativeEmptyString() {
        List<String> result = permGen.generatePermutationsIterative("");
        
        assertEquals(1, result.size(), "Empty string should have one permutation");
        assertEquals("", result.get(0), "Permutation should be empty string");
    }
    
    /**
     * Test 10: Iterative algorithm - two characters
     */
    @Test
    void testIterativeTwoCharacters() {
        List<String> result = permGen.generatePermutationsIterative("ab");
        
        assertEquals(2, result.size(), "Two characters should have 2 permutations");
        assertTrue(result.contains("ab"), "Should contain 'ab'");
        assertTrue(result.contains("ba"), "Should contain 'ba'");
    }
    
    /**
     * Test 11: Iterative algorithm - three characters
     */
    @Test
    void testIterativeThreeCharacters() {
        List<String> result = permGen.generatePermutationsIterative("abc");
        
        assertEquals(6, result.size(), "Three characters should have 6 permutations");
        assertTrue(result.contains("abc"), "Should contain 'abc'");
        assertTrue(result.contains("acb"), "Should contain 'acb'");
        assertTrue(result.contains("bac"), "Should contain 'bac'");
        assertTrue(result.contains("bca"), "Should contain 'bca'");
        assertTrue(result.contains("cab"), "Should contain 'cab'");
        assertTrue(result.contains("cba"), "Should contain 'cba'");
    }
    
    /**
     * Test 12: Iterative algorithm with duplicates excluded
     */
    @Test
    void testIterativeExcludingDuplicates() {
        permGen.setAllowDuplicates(false);
        List<String> result = permGen.generatePermutationsIterative("aab");
        
        assertEquals(3, result.size(), "Should have exactly 3 unique permutations");
        long uniqueCount = result.stream().distinct().count();
        assertEquals(3, uniqueCount, "All permutations should be unique");
    }
    
    /**
     * Test 13: Null input for iterative algorithm should throw exception
     */
    @Test
    void testIterativeNullInput() {
        assertThrows(IllegalArgumentException.class, () -> {
            permGen.generatePermutationsIterative(null);
        }, "Should throw IllegalArgumentException for null input");
    }
    
    /**
     * Test 14: Recursive and iterative should produce same results
     */
    @Test
    void testRecursiveAndIterativeProduceSameResults() {
        String input = "abc";
        
        List<String> recursive = permGen.generatePermutationsRecursive(input);
        List<String> iterative = permGen.generatePermutationsIterative(input);
        
        assertEquals(recursive.size(), iterative.size(), 
            "Both methods should produce same number of permutations");
        
        for (String perm : recursive) {
            assertTrue(iterative.contains(perm), 
                "Iterative should contain all permutations from recursive");
        }
    }
    
    /**
     * Test 15: Test with all same characters
     */
    @Test
    void testAllSameCharacters() {
        List<String> result = permGen.generatePermutationsRecursive("aaa");
        
        assertTrue(result.size() >= 1, "Should have at least one permutation");
        assertTrue(result.contains("aaa"), "Should contain 'aaa'");
    }
    
    /**
     * Test 16: Test case-sensitive permutations
     */
    @Test
    void testCaseSensitiveCharacters() {
        List<String> result = permGen.generatePermutationsRecursive("aA");
        
        assertEquals(2, result.size(), "Case-sensitive characters should be treated differently");
        assertTrue(result.contains("aA"), "Should contain 'aA'");
        assertTrue(result.contains("Aa"), "Should contain 'Aa'");
    }
    
    /**
     * Test 17: Test string with numbers
     */
    @Test
    void testStringWithNumbers() {
        List<String> result = permGen.generatePermutationsRecursive("12");
        
        assertEquals(2, result.size(), "Should have 2 permutations");
        assertTrue(result.contains("12"), "Should contain '12'");
        assertTrue(result.contains("21"), "Should contain '21'");
    }
    
    /**
     * Test 18: Test long input (performance check)
     */
    @Test
    void testLongInput() {
        String input = "012345";
        
        List<String> result = permGen.generatePermutationsRecursive(input);
        
        assertEquals(720, result.size(), "6 characters should have 720 permutations");
    }
    
    /**
     * Test 19: Test isAllowDuplicates getter
     */
    @Test
    void testIsAllowDuplicates() {
        assertTrue(permGen.isAllowDuplicates(), "Default should allow duplicates");
        
        permGen.setAllowDuplicates(false);
        assertFalse(permGen.isAllowDuplicates(), "Should reflect changed state");
    }
    
    /**
     * Test 20: Test setAllowDuplicates setter
     */
    @Test
    void testSetAllowDuplicates() {
        permGen.setAllowDuplicates(false);
        
        List<String> result = permGen.generatePermutationsRecursive("aab");
        assertEquals(3, result.size(), "Should exclude duplicates when set to false");
        
        permGen.setAllowDuplicates(true);
        result = permGen.generatePermutationsRecursive("aab");
        assertTrue(result.size() >= 3, "Should allow duplicates when set to true");
    }
    
    /**
     * Test 21: Verify permutation correctness - all characters present
     */
    @Test
    void testPermutationCorrectness() {
        List<String> result = permGen.generatePermutationsRecursive("abc");
        
        for (String perm : result) {
            assertEquals(3, perm.length(), "Each permutation should have 3 characters");
            assertEquals(1, perm.chars().filter(c -> c == 'a').count(), 
                "Should contain exactly one 'a'");
            assertEquals(1, perm.chars().filter(c -> c == 'b').count(), 
                "Should contain exactly one 'b'");
            assertEquals(1, perm.chars().filter(c -> c == 'c').count(), 
                "Should contain exactly one 'c'");
        }
    }
}

