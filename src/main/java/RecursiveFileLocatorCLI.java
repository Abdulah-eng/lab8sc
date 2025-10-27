import java.util.List;
import java.util.Map;

/**
 * RecursiveFileLocatorCLI - Command-line interface for recursive file locating
 * 
 * This class processes command-line arguments and provides an interface
 * for locating files recursively within directory structures.
 * 
 * Usage: java RecursiveFileLocatorCLI [--case-insensitive] directory_path file1 [file2 ...]
 * 
 * @author Abdullah Ijaz
 * @version 1.0
 */
public class RecursiveFileLocatorCLI {
    
    /**
     * Main entry point for command-line file locating
     * 
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        if (args.length < 2) {
            displayHelp();
            return;
        }
        
        boolean caseSensitive = true;
        int argIndex = 0;
        
        // Check for case-insensitive flag
        if (args[0].equals("--case-insensitive")) {
            caseSensitive = false;
            argIndex = 1;
        }
        
        if (args.length - argIndex < 2) {
            displayHelp();
            return;
        }
        
        String directoryPath = args[argIndex];
        
        // Collect all file names to search for
        String[] fileNames = new String[args.length - argIndex - 1];
        System.arraycopy(args, argIndex + 1, fileNames, 0, fileNames.length);
        
        RecursiveFileLocator locator = new RecursiveFileLocator(caseSensitive);
        
        // If multiple files specified, use multi-file search
        if (fileNames.length > 1) {
            locateBatchFiles(locator, directoryPath, fileNames);
        } else {
            // Single file search with count
            locateSingleFile(locator, directoryPath, fileNames[0]);
        }
    }
    
    /**
     * Locates a single file and displays results with occurrence count
     * 
     * @param locator the RecursiveFileLocator instance
     * @param directoryPath the directory to search within
     * @param fileName the target file name
     */
    private static void locateSingleFile(RecursiveFileLocator locator, String directoryPath, String fileName) {
        System.out.println("Locating file: " + fileName);
        System.out.println("Search directory: " + directoryPath);
        System.out.println("Case sensitive: " + locator.isCaseSensitive());
        System.out.println("-------------------");
        
        List<String> matches = locator.locateFiles(directoryPath, fileName);
        int count = matches.size();
        
        if (count > 0) {
            System.out.println("Found " + count + " occurrence(s):");
            for (String path : matches) {
                System.out.println("  - " + path);
            }
        } else {
            System.out.println("File not found: " + fileName);
        }
    }
    
    /**
     * Locates multiple files and displays results for each
     * 
     * @param locator the RecursiveFileLocator instance
     * @param directoryPath the directory to search within
     * @param fileNames the array of target filenames
     */
    private static void locateBatchFiles(RecursiveFileLocator locator, String directoryPath, String[] fileNames) {
        System.out.println("Locating multiple files in directory: " + directoryPath);
        System.out.println("Case sensitive: " + locator.isCaseSensitive());
        System.out.println("========================================");
        
        Map<String, List<String>> searchResults = locator.locateMultipleFiles(directoryPath, fileNames);
        
        for (String fileName : fileNames) {
            List<String> paths = searchResults.get(fileName);
            int count = paths.size();
            
            System.out.println("\nFile: " + fileName);
            if (count > 0) {
                System.out.println("  Found " + count + " occurrence(s):");
                for (String path : paths) {
                    System.out.println("    - " + path);
                }
            } else {
                System.out.println("  Not found");
            }
        }
    }
    
    /**
     * Displays usage instructions for the program
     */
    private static void displayHelp() {
        System.out.println("Usage:");
        System.out.println("  java RecursiveFileLocatorCLI [--case-insensitive] <directory_path> <file1> [file2 ...]");
        System.out.println();
        System.out.println("Options:");
        System.out.println("  --case-insensitive  Perform case-insensitive matching");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("  java RecursiveFileLocatorCLI C:\\Users test.txt");
        System.out.println("  java RecursiveFileLocatorCLI --case-insensitive C:\\Users test.txt README.md");
        System.out.println("  java RecursiveFileLocatorCLI . file1.txt file2.txt file3.txt");
    }
}

