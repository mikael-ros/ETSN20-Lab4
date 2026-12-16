import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A simple search program for the course ETSN20
 * Run with java Search.java, after using javac Search.java
 */
public class Search {
    public static void main(String[] args) {
        if (args.length < 2)
        {
            System.out.println("File and or query were not supplied");
            System.out.println("Usage: java Search.java <query> <file> <optional: case sensitive (disabled by default)>");
            System.out.println("Example: java Search.java burger test-input");
            return;
        }
        
        String query = args[0];
        File file = new File(args[1]);
        Boolean caseSensitive = args.length == 3 ? args[2].toLowerCase() == "true" : true;

        Pattern pattern = Pattern.compile(query, caseSensitive ? 0 : Pattern.CASE_INSENSITIVE);
        
        try (Scanner scanner = new Scanner(file)) {
            int lineIndex = 1;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                Matcher matcher = pattern.matcher(line);

                if (matcher.find()) {
                    System.out.println("Line " + lineIndex + ": " + line);
                }

                lineIndex++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + file);
        } catch (java.util.regex.PatternSyntaxException e) {
            System.out.println("Invalid regex: " + e.getMessage());
        }
    }
}
