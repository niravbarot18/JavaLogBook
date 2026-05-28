import java.io.*;

public class FileCopy {
    public static void main(String[] args) {
        // Source and destination file paths
        String sourceFile = "source.txt";
        String destinationFile = "destination.txt";

        try (
            FileReader fileReader = new FileReader(sourceFile);
            FileWriter fileWriter = new FileWriter(destinationFile)
        ) {
            int character;
            while ((character = fileReader.read()) != -1) {
                fileWriter.write(character); // Copying content character by character
            }
            System.out.println("File copied successfully!");
        } catch (IOException e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}
