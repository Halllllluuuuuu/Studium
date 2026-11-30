import java.io.File;
import java.time.LocalDate;
import java.util.Scanner;

public class PackageExamples {
    public static void main(String[] args) {
        LocalDate flightDate = LocalDate.of(2026, 11, 30);
        System.out.println(flightDate.plusDays(1));

        File flightFile = new File("fluege.csv");
        if (flightFile.isFile()) {
            System.out.println("Datei vorhanden: " + flightFile.getName());
        } else {
            System.out.println("Keine normale Datei gefunden.");
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Zielort: ");
            String destination = scanner.nextLine();
            System.out.println("Dein Zielort: " + destination);
        }
    }
}
