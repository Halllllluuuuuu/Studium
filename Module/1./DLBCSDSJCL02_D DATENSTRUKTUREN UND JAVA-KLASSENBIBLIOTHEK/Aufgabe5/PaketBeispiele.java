import java.time.LocalDate;
import java.io.File;
import java.util.Scanner;

public class PaketBeispiele {

    public static void main(String[] args) {

        System.out.println("Beispiel java.time:");

        LocalDate flightDate = LocalDate.of(2026, 11, 30);
        LocalDate alternativeDate = flightDate.plusDays(1);

        System.out.println(alternativeDate);

        System.out.println("\nBeispiel java.io:");

        File flightFile = new File("fluege.csv");

        if (flightFile.isFile()) {
            System.out.println(
                "Datei vorhanden: " + flightFile.getName()
            );
        } else {
            System.out.println("Keine normale Datei gefunden.");
        }

        System.out.println("\nBeispiel java.util:");

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Gewünschter Zielort: ");
            String destination = scanner.nextLine();
            System.out.println("Dein Zielort: " + destination);
        }
    }
}