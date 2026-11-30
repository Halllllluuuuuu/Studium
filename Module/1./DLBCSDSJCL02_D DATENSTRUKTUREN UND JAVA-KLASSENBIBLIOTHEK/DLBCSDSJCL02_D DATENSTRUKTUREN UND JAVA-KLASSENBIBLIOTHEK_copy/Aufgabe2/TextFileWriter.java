import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TextFileWriter {
    public static void writeToFile(String text, String fileName)
            throws IOException {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(text);
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Text: ");
            String text = scanner.nextLine();
            System.out.print("Dateiname: ");
            String fileName = scanner.nextLine();
            writeToFile(text, fileName);
            System.out.println("Datei gespeichert.");
        } catch (IOException exception) {
            System.err.println("Schreibfehler: " + exception.getMessage());
        }
    }
}
