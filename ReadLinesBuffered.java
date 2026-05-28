import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReadLinesBuffered {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter multiple lines of text (type 'exit' to stop):");

        String line;
        while ((line = reader.readLine()) != null) { // Read a full line
            if (line.equalsIgnoreCase("exit")) { // Stop reading if "exit" is entered
                break;
            }
            System.out.println("You entered: " + line);
        }

        reader.close(); // Close the reader
        System.out.println("Program terminated.");
    }
}
