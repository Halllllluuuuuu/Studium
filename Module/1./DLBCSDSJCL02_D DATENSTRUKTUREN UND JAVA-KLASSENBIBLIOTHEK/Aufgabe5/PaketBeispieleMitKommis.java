// java.time: LocalDate stellt ein Datum ohne Uhrzeit und Zeitzone dar.
import java.time.LocalDate;
// java.io: File beschreibt Datei- und Verzeichnispfade.
import java.io.File;
// java.util: Scanner kann Eingaben aus verschiedenen Quellen lesen.
import java.util.Scanner;

/**
 * Aufgabe 5: Je ein Beispiel für java.time, java.io und java.util.
 * Berechnet einen Ersatztermin, prüft einen Dateipfad und liest einen Zielort.
 */
public class PaketBeispiele {

    /**
     * Führt die drei Paketbeispiele nacheinander aus.
     *
     * @param args wird in diesem Beispiel nicht verwendet
     */
    public static void main(String[] args) {

        // Beispiel 1: Mit einer Bibliotheksklasse einen Ersatztermin berechnen.
        System.out.println("Beispiel java.time:");

        // of() erzeugt das Datum aus Jahr, Monat und Tag.
        LocalDate flightDate = LocalDate.of(2026, 11, 30);
        // plusDays(1) liefert ein neues Datum: den 1. Dezember 2026. Der
        // Monatswechsel wird berücksichtigt; flightDate bleibt unverändert.
        LocalDate alternativeDate = flightDate.plusDays(1);

        // Die Standarddarstellung des Datums ergibt die Ausgabe 2026-12-01.
        System.out.println(alternativeDate);

        // Beispiel 2: Prüfen, ob eine reguläre
        // Datei unter einem Pfad vorhanden ist.
        System.out.println("\nBeispiel java.io:");

        // Erzeugt nur ein Pfadobjekt, keine neue Datei. Der relative Pfad
        // bezieht sich auf das Arbeitsverzeichnis des Programms.
        File flightFile = new File("fluege.csv");

        // isFile() prüft auf eine vorhandene reguläre Datei. Ein Verzeichnis
        // erfüllt diese Bedingung nicht. Bei Erfolg liefert getName() den
        // Dateinamen ohne übergeordneten Pfad. Die Prüfung ersetzt keine
        // Fehlerbehandlung beim späteren Öffnen.
        if (flightFile.isFile()) {
            System.out.println(
                "Datei vorhanden: " + flightFile.getName()
            );
        } else {
            System.out.println("Keine normale Datei gefunden.");
        }

        // Beispiel 3: Einen Zielort von der Konsole einlesen und bestätigen.
        System.out.println("\nBeispiel java.util:");

        // Der Scanner liest aus System.in und wird nach dem Block geschlossen.
        // Dabei wird auch System.in geschlossen; weitere Eingaben sind in
        // diesem Beispiel danach nicht vorgesehen.
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Gewünschter Zielort: ");
            // nextLine() liest die ganze Zeile. So bleibt auch New York als
            // zusammenhängende Eingabe einschließlich Leerzeichen erhalten.
            String destination = scanner.nextLine();
            // Gibt den eingelesenen Zielort zur Kontrolle aus.
            System.out.println("Dein Zielort: " + destination);
        }
    }
}