import java.util.List;
import java.util.Map;

/**
 * FileSearchMain - Main class for command-line file search operations
 * 
 * This class handles command-line arguments and provides an interface
 * for searching files recursively in a directory.
 * 
 * Usage: java FileSearchMain [--case-insensitive] directory_path file1 [file2 ...]
 * 
 * @author Abdullah Ijaz
 * @version 1.0
 */
public class FileSearchMain {
    
    /**
     * Main method to handle command-line file search
     * 
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        if (args.length < 2) {
            printUsage();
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
            printUsage();
            return;
        }
        
        String directoryPath = args[argIndex];
        
        // Collect all file names to search for
        String[] fileNames = new String[args.length - argIndex - 1];
        System.arraycopy(args, argIndex + 1, fileNames, 0, fileNames.length);
        
        FileSearch fileSearch = new FileSearch(caseSensitive);
        
        // If multiple files specified, use multi-file search
        if (fileNames.length > 1) {
            searchMultipleFiles(fileSearch, directoryPath, fileNames);
        } else {
            // Single file search with count
            searchSingleFile(fileSearch, directoryPath, fileNames[0]);
        }
    }
    
    /**
     * Searches for a single file and displays results with count
     * 
     * @param fileSearch the FileSearch instance
     * @param directoryPath the directory to search
     * @param fileName the file name to search for
     */
    private static void searchSingleFile(FileSearch fileSearch, String directoryPath, String fileName) {
        System.out.println("Searching for file: " + fileName);
        System.out.println("In directory: " + directoryPath);
        System.out.println("Case sensitive: " + fileSearch.isCaseSensitive());
        System.out.println("-------------------");
        
        List<String> results = fileSearch.searchFile(directoryPath, fileName);
        int count = results.size();
        
        if (count > 0) {
            System.out.println("Found " + count + " occurrence(s):");
            for (String path : results) {
                System.out.println("  - " + path);
            }
        } else {
            System.out.println("File not found: " + fileName);
        }
    }
    
    /**
     * Searches for multiple files and displays results
     * 
     * @param fileSearch the FileSearch instance
     * @param directoryPath the directory to search
     * @param fileNames the array of file names to search for
     */
    private static void searchMultipleFiles(FileSearch fileSearch, String directoryPath, String[] fileNames) {
        System.out.println("Searching for multiple files in directory: " + directoryPath);
        System.out.println("Case sensitive: " + fileSearch.isCaseSensitive());
        System.out.println("========================================");
        
        Map<String, List<String>> results = fileSearch.searchMultipleFiles(directoryPath, fileNames);
        
        for (String fileName : fileNames) {
            List<String> paths = results.get(fileName);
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
     * Prints usage information for the program
     */
    private static void printUsage() {
        System.out.println("Usage:");
        System.out.println("  java FileSearchMain [--case-insensitive] <directory_path> <file1> [file2 ...]");
        System.out.println();
        System.out.println("Options:");
        System.out.println("  --case-insensitive  Perform case-insensitive search");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("  java FileSearchMain C:\\Users test.txt");
        System.out.println("  java FileSearchMain --case-insensitive C:\\Users test.txt README.md");
        System.out.println("  java FileSearchMain . file1.txt file2.txt file3.txt");
    }
}

