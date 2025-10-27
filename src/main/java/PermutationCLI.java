import java.util.List;
import java.util.Scanner;

/**
 * PermutationCLI - Interactive CLI for generating string permutations
 * 
 * Provides both interactive and command-line interfaces for exploring
 * all possible arrangements of characters in strings.
 * 
 * @author Abdullah Ijaz
 * @version 1.0
 */
public class PermutationCLI {
    
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Main entry point supporting command-line and interactive operation
     * 
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        if (args.length > 0) {
            // Command-line mode
            parseArguments(args);
        } else {
            // Interactive mode
            runInteractive();
        }
    }
    
    /**
     * Parses and processes command-line arguments
     * 
     * @param args command-line arguments
     */
    private static void parseArguments(String[] args) {
        if (args.length == 1 && args[0].equals("--help")) {
            showHelp();
            return;
        }
        
        boolean allowDuplicates = true;
        String mode = "recursive";
        String input = "";
        
        for (String arg : args) {
            if (arg.equals("--no-duplicates")) {
                allowDuplicates = false;
            } else if (arg.equals("--iterative")) {
                mode = "iterative";
            } else if (arg.equals("--compare")) {
                mode = "compare";
            } else if (arg.equals("--recursive")) {
                mode = "recursive";
            } else if (!arg.startsWith("--")) {
                input = arg;
            }
        }
        
        if (input.isEmpty()) {
            System.err.println("ERROR: No input string provided");
            showHelp();
            return;
        }
        
        executeGeneration(input, allowDuplicates, mode);
    }
    
    /**
     * Runs interactive mode for exploration of permutations
     */
    private static void runInteractive() {
        System.out.println("================================================");
        System.out.println("    Permutation Generator (Interactive)");
        System.out.println("================================================");
        System.out.println();
        
        boolean active = true;
        
        while (active) {
            System.out.print("Enter a string (or 'quit' to exit): ");
            String input = scanner.nextLine().trim();
            
            if (input.equalsIgnoreCase("quit") || input.equalsIgnoreCase("exit")) {
                active = false;
                continue;
            }
            
            if (input.isEmpty()) {
                System.out.println("ERROR: Input cannot be empty");
                continue;
            }
            
            if (input.length() > 8) {
                System.out.println("WARNING: Large input may take significant time to process");
                System.out.print("Continue? (y/n): ");
                String response = scanner.nextLine().trim();
                if (!response.equalsIgnoreCase("y") && !response.equalsIgnoreCase("yes")) {
                    continue;
                }
            }
            
            // Configure duplicate handling
            System.out.print("Allow duplicate permutations? (y/n) [default: y]: ");
            String duplicateResponse = scanner.nextLine().trim();
            boolean allowDuplicates = duplicateResponse.isEmpty() || duplicateResponse.equalsIgnoreCase("y");
            
            // Select algorithm
            System.out.print("Choose algorithm (recursive/iterative/compare) [default: recursive]: ");
            String modeResponse = scanner.nextLine().trim();
            String mode = modeResponse.isEmpty() ? "recursive" : modeResponse.toLowerCase();
            
            if (!mode.equals("recursive") && !mode.equals("iterative") && !mode.equals("compare")) {
                System.out.println("Invalid option, using recursive");
                mode = "recursive";
            }
            
            executeGeneration(input, allowDuplicates, mode);
            System.out.println();
        }
        
        System.out.println("Goodbye!");
        scanner.close();
    }
    
    /**
     * Executes permutation generation and displays results
     * 
     * @param input the input string
     * @param allowDuplicates whether to keep duplicate permutations
     * @param mode the generation mode (recursive, iterative, or compare)
     */
    private static void executeGeneration(String input, boolean allowDuplicates, String mode) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Generating permutations for: \"" + input + "\"");
        System.out.println("Allow duplicates: " + allowDuplicates);
        System.out.println("Mode: " + mode);
        System.out.println("=".repeat(60) + "\n");
        
        PermutationGenerator generator = new PermutationGenerator(allowDuplicates);
        long startTime = System.currentTimeMillis();
        
        List<String> permutations;
        
        if (mode.equals("recursive")) {
            permutations = generator.generateRecursive(input);
        } else if (mode.equals("iterative")) {
            permutations = generator.generateIterative(input);
        } else {
            // Comparison mode
            System.out.println(generator.benchmarkBothMethods(input));
            return;
        }
        
        long endTime = System.currentTimeMillis();
        
        System.out.println("Generated " + permutations.size() + " permutation(s)");
        System.out.println("Time taken: " + (endTime - startTime) + " ms");
        System.out.println();
        
        if (permutations.size() <= 20) {
            System.out.println("Permutations:");
            for (int i = 0; i < permutations.size(); i++) {
                System.out.printf("%3d. %s%n", i + 1, permutations.get(i));
            }
        } else {
            System.out.println("First 20 permutations:");
            for (int i = 0; i < 20; i++) {
                System.out.printf("%3d. %s%n", i + 1, permutations.get(i));
            }
            System.out.println("... and " + (permutations.size() - 20) + " more");
        }
    }
    
    /**
     * Displays usage instructions and examples
     */
    private static void showHelp() {
        System.out.println("Usage:");
        System.out.println("  java PermutationCLI [OPTIONS] <input_string>");
        System.out.println();
        System.out.println("Options:");
        System.out.println("  --recursive      Use recursive algorithm (default)");
        System.out.println("  --iterative      Use iterative algorithm");
        System.out.println("  --compare        Compare performance of both algorithms");
        System.out.println("  --no-duplicates  Exclude duplicate permutations");
        System.out.println("  --help           Show this help message");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("  java PermutationCLI abc");
        System.out.println("  java PermutationCLI --iterative --no-duplicates aab");
        System.out.println("  java PermutationCLI --compare hello");
        System.out.println();
        System.out.println("Interactive Mode:");
        System.out.println("  Run without arguments to enter interactive mode");
    }
}

