import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * RecursiveFileLocator - A utility for finding files recursively in directory structures
 * 
 * This utility provides recursive search capabilities for locating files within
 * directory hierarchies. Features include configurable case sensitivity, batch
 * searching, and comprehensive matching options.
 * 
 * @author Abdullah Ijaz
 * @version 1.0
 */
public class RecursiveFileLocator {
    
    private boolean caseSensitive;
    
    /**
     * Constructs a file locator with case-sensitive matching by default
     */
    public RecursiveFileLocator() {
        this.caseSensitive = true;
    }
    
    /**
     * Constructs a file locator with specified case sensitivity
     * 
     * @param caseSensitive whether filename matching should be case-sensitive
     */
    public RecursiveFileLocator(boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
    }
    
    /**
     * Locates all instances of a file within a directory and its subdirectories
     * 
     * @param directoryPath the root directory to begin searching from
     * @param fileName the target filename to locate
     * @return list of absolute paths where matches were found
     * @throws IllegalArgumentException if parameters are null or empty
     */
    public List<String> locateFiles(String directoryPath, String fileName) {
        if (directoryPath == null || directoryPath.isEmpty()) {
            throw new IllegalArgumentException("Directory path cannot be null or empty");
        }
        if (fileName == null || fileName.isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }
        
        List<String> foundPaths = new ArrayList<>();
        File rootDir = new File(directoryPath);
        
        if (!rootDir.exists()) {
            System.err.println("ERROR: Directory does not exist: " + directoryPath);
            return foundPaths;
        }
        
        if (!rootDir.isDirectory()) {
            System.err.println("ERROR: Path is not a directory: " + directoryPath);
            return foundPaths;
        }
        
        deepSearch(rootDir, fileName, foundPaths);
        return foundPaths;
    }
    
    /**
     * Private recursive method to traverse directory tree and find matching files
     * 
     * @param currentDir the directory currently being examined
     * @param targetName the filename we're searching for
     * @param output list that accumulates found file paths
     */
    private void deepSearch(File currentDir, String targetName, List<String> output) {
        File[] directoryContents = currentDir.listFiles();
        
        if (directoryContents == null) {
            return;
        }
        
        for (File item : directoryContents) {
            if (item.isDirectory()) {
                // Recursively explore subdirectory
                deepSearch(item, targetName, output);
            } else {
                // Check if filename matches our target
                String itemName = item.getName();
                boolean matches = caseSensitive ? 
                    itemName.equals(targetName) : 
                    itemName.equalsIgnoreCase(targetName);
                
                if (matches) {
                    output.add(item.getAbsolutePath());
                }
            }
        }
    }
    
    /**
     * Locates multiple files within a directory structure
     * 
     * @param directoryPath the starting directory path
     * @param fileNames variable number of filenames to locate
     * @return mapping from filename to list of found paths
     */
    public java.util.Map<String, List<String>> locateMultipleFiles(String directoryPath, String... fileNames) {
        java.util.Map<String, List<String>> searchResults = new java.util.HashMap<>();
        
        for (String filename : fileNames) {
            searchResults.put(filename, locateFiles(directoryPath, filename));
        }
        
        return searchResults;
    }
    
    /**
     * Counts occurrences of a specific file within the directory tree
     * 
     * @param directoryPath the root directory to search within
     * @param fileName the filename to count occurrences of
     * @return number of times the file appears
     */
    public int countFiles(String directoryPath, String fileName) {
        List<String> matches = locateFiles(directoryPath, fileName);
        return matches.size();
    }
    
    /**
     * Configures case sensitivity for filename matching
     * 
     * @param caseSensitive whether to perform case-sensitive matching
     */
    public void configureCaseSensitivity(boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
    }
    
    /**
     * Checks if case-sensitive matching is currently enabled
     * 
     * @return true if matching is case-sensitive, false otherwise
     */
    public boolean isCaseSensitive() {
        return caseSensitive;
    }
}

