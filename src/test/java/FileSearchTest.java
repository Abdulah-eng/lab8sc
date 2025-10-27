import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * JUnit test cases for FileSearch class
 * 
 * Tests cover:
 * - Base cases (empty directory, single file, no subdirectories)
 * - Recursive cases (nested directories, multiple levels)
 * - Edge cases (file not found, invalid directory, case sensitivity)
 * - Enhancements (multiple files, counting, case-insensitive search)
 * 
 * @author Abdullah Ijaz
 * @version 1.0
 */
public class FileSearchTest {
    
    private FileSearch fileSearch;
    
    @TempDir
    Path tempDir;
    
    /**
     * Sets up test fixtures before each test
     */
    @BeforeEach
    void setUp() {
        fileSearch = new FileSearch();
    }
    
    /**
     * Test 1: Search for a file that exists in the root directory (base case)
     */
    @Test
    void testSearchFileInRootDirectory() throws IOException {
        // Create a test file in the root
        File testFile = new File(tempDir.toFile(), "test.txt");
        testFile.createNewFile();
        
        List<String> results = fileSearch.searchFile(tempDir.toString(), "test.txt");
        
        assertEquals(1, results.size(), "Should find exactly one file");
        assertTrue(results.get(0).contains("test.txt"), "Result should contain the filename");
    }
    
    /**
     * Test 2: Search for a file in a subdirectory (recursive case)
     */
    @Test
    void testSearchFileInSubdirectory() throws IOException {
        // Create subdirectory structure
        File subDir = new File(tempDir.toFile(), "subdir");
        subDir.mkdirs();
        
        File testFile = new File(subDir, "nested.txt");
        testFile.createNewFile();
        
        List<String> results = fileSearch.searchFile(tempDir.toString(), "nested.txt");
        
        assertEquals(1, results.size(), "Should find file in subdirectory");
        assertTrue(results.get(0).contains("nested.txt"), "Result should contain the filename");
    }
    
    /**
     * Test 3: Search for a file that does not exist (edge case)
     */
    @Test
    void testSearchFileNotFound() {
        List<String> results = fileSearch.searchFile(tempDir.toString(), "nonexistent.txt");
        
        assertEquals(0, results.size(), "Should not find any files");
    }
    
    /**
     * Test 4: Search with empty string (edge case - should throw exception)
     */
    @Test
    void testSearchWithEmptyDirectoryPath() {
        assertThrows(IllegalArgumentException.class, () -> {
            fileSearch.searchFile("", "test.txt");
        }, "Should throw IllegalArgumentException for empty directory path");
    }
    
    /**
     * Test 5: Search with null directory path (edge case - should throw exception)
     */
    @Test
    void testSearchWithNullDirectoryPath() {
        assertThrows(IllegalArgumentException.class, () -> {
            fileSearch.searchFile(null, "test.txt");
        }, "Should throw IllegalArgumentException for null directory path");
    }
    
    /**
     * Test 6: Search with empty file name (edge case - should throw exception)
     */
    @Test
    void testSearchWithEmptyFileName() {
        assertThrows(IllegalArgumentException.class, () -> {
            fileSearch.searchFile(tempDir.toString(), "");
        }, "Should throw IllegalArgumentException for empty file name");
    }
    
    /**
     * Test 7: Search with null file name (edge case - should throw exception)
     */
    @Test
    void testSearchWithNullFileName() {
        assertThrows(IllegalArgumentException.class, () -> {
            fileSearch.searchFile(tempDir.toString(), null);
        }, "Should throw IllegalArgumentException for null file name");
    }
    
    /**
     * Test 8: Search with non-existent directory
     */
    @Test
    void testSearchWithNonExistentDirectory() {
        List<String> results = fileSearch.searchFile("nonexistent/path/here", "test.txt");
        
        assertEquals(0, results.size(), "Should return empty list for non-existent directory");
    }
    
    /**
     * Test 9: Case-sensitive search (find exact match only)
     */
    @Test
    void testCaseSensitiveSearch() throws IOException {
        File upperFile = new File(tempDir.toFile(), "Test.TXT");
        File lowerFile = new File(tempDir.toFile(), "test.txt");
        
        upperFile.createNewFile();
        lowerFile.createNewFile();
        
        fileSearch.setCaseSensitive(true);
        List<String> results = fileSearch.searchFile(tempDir.toString(), "test.txt");
        
        assertEquals(1, results.size(), "Case-sensitive search should find only exact match");
    }
    
    /**
     * Test 10: Case-insensitive search
     */
    @Test
    void testCaseInsensitiveSearch() throws IOException {
        File upperFile = new File(tempDir.toFile(), "Test.TXT");
        File lowerFile = new File(tempDir.toFile(), "test.txt");
        
        upperFile.createNewFile();
        lowerFile.createNewFile();
        
        fileSearch.setCaseSensitive(false);
        List<String> results = fileSearch.searchFile(tempDir.toString(), "test.txt");
        
        assertEquals(2, results.size(), "Case-insensitive search should find both files");
    }
    
    /**
     * Test 11: Search for multiple files with same name
     */
    @Test
    void testSearchMultipleOccurrences() throws IOException {
        // Create multiple occurrences of the same file
        File testFile1 = new File(tempDir.toFile(), "duplicate.txt");
        File subDir = new File(tempDir.toFile(), "subdir");
        subDir.mkdirs();
        File testFile2 = new File(subDir, "duplicate.txt");
        
        testFile1.createNewFile();
        testFile2.createNewFile();
        
        List<String> results = fileSearch.searchFile(tempDir.toString(), "duplicate.txt");
        
        assertEquals(2, results.size(), "Should find multiple occurrences");
    }
    
    /**
     * Test 12: Count file occurrences (enhancement)
     */
    @Test
    void testCountFileOccurrences() throws IOException {
        File testFile1 = new File(tempDir.toFile(), "count.txt");
        File subDir = new File(tempDir.toFile(), "subdir");
        subDir.mkdirs();
        File testFile2 = new File(subDir, "count.txt");
        File subSubDir = new File(subDir, "nested");
        subSubDir.mkdirs();
        File testFile3 = new File(subSubDir, "count.txt");
        
        testFile1.createNewFile();
        testFile2.createNewFile();
        testFile3.createNewFile();
        
        int count = fileSearch.countFileOccurrences(tempDir.toString(), "count.txt");
        
        assertEquals(3, count, "Should count all occurrences");
    }
    
    /**
     * Test 13: Search for multiple different files (enhancement)
     */
    @Test
    void testSearchMultipleDifferentFiles() throws IOException {
        File file1 = new File(tempDir.toFile(), "file1.txt");
        File file2 = new File(tempDir.toFile(), "file2.txt");
        File subDir = new File(tempDir.toFile(), "subdir");
        subDir.mkdirs();
        File file3 = new File(subDir, "file3.txt");
        
        file1.createNewFile();
        file2.createNewFile();
        file3.createNewFile();
        
        Map<String, List<String>> results = fileSearch.searchMultipleFiles(
            tempDir.toString(), 
            "file1.txt", "file2.txt", "file3.txt", "nonexistent.txt"
        );
        
        assertEquals(3, results.size(), "Should return results for all requested files");
        assertEquals(1, results.get("file1.txt").size(), "Should find file1");
        assertEquals(1, results.get("file2.txt").size(), "Should find file2");
        assertEquals(1, results.get("file3.txt").size(), "Should find file3");
        assertEquals(0, results.get("nonexistent.txt").size(), "Should not find nonexistent file");
    }
    
    /**
     * Test 14: Deeply nested directory structure (recursive edge case)
     */
    @Test
    void testDeeplyNestedDirectories() throws IOException {
        File current = tempDir.toFile();
        
        // Create 5 levels of nested directories
        for (int i = 0; i < 5; i++) {
            current = new File(current, "level" + i);
            current.mkdirs();
        }
        
        File testFile = new File(current, "deep.txt");
        testFile.createNewFile();
        
        List<String> results = fileSearch.searchFile(tempDir.toString(), "deep.txt");
        
        assertEquals(1, results.size(), "Should find file in deeply nested directory");
    }
    
    /**
     * Test 15: Search in empty directory (base case)
     */
    @Test
    void testSearchInEmptyDirectory() {
        List<String> results = fileSearch.searchFile(tempDir.toString(), "any.txt");
        
        assertEquals(0, results.size(), "Should find no files in empty directory");
    }
    
    /**
     * Test 16: Verify all results are absolute paths
     */
    @Test
    void testResultsAreAbsolutePaths() throws IOException {
        File testFile = new File(tempDir.toFile(), "test.txt");
        testFile.createNewFile();
        
        List<String> results = fileSearch.searchFile(tempDir.toString(), "test.txt");
        
        assertEquals(1, results.size(), "Should find one file");
        assertTrue(results.get(0).contains(File.separator), "Result should contain path separator");
        assertTrue(results.get(0).endsWith("test.txt"), "Result should end with filename");
    }
}

