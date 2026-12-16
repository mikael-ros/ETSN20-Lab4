import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * A simple search program for the course ETSN20
 * Run with java Search.java, after using javac Search.java
 */
public class Search {
    public static void main(String[] args) {
        if (args.length < 2)
        {
            System.out.println("File and or query were not supplied");
            System.out.println("Usage: java Search.java <query> <file> <optional: fuzzy (enabled by default)>");
            System.out.println("Example: java Search.java burger test-input");
            return;
        }
        
        String query = args[0];
        File file = new File(args[1]);
        Boolean fuzzy = args.length == 3 ? args[2].toLowerCase() == "true" : true;
        
        try (Scanner scanner = new Scanner(file)) {
            int lineIndex = 1;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String modifiedLine = fuzzy ? line.toLowerCase() : line;
                String modifiedQuery = fuzzy ? query.toLowerCase() : query;
                if (modifiedLine.contains(modifiedQuery))
                    System.out.println("Line " + lineIndex + ": " + line);
                lineIndex++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
