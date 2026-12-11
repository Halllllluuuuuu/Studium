// FileWriter schreibt Zeichen in eine Datei. IOException steht für E/A-Fehler;
// Scanner wird für die Eingabe über die Konsole benötigt.
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Aufgabe 2: Einen eingegebenen Text mit writeToFile in eine Datei schreiben.
 * Text und Dateiname werden über die Konsole eingegeben.
 */
public class Main {

    /**
     * Schreibt einen Text in eine neue oder vorhandene Datei.
     * Bei einer vorhandenen Datei wird der bisherige Inhalt überschrieben.
     *
     * @param text der zu speichernde Text
     * @param fileName Name oder Pfad der Zieldatei
     * @throws IOException wenn das Öffnen, Schreiben oder Schließen fehlschlägt
     */
    public static void writeToFile(String text, String fileName)
            throws IOException {

        // Dieser FileWriter legt eine fehlende Datei an. Eine vorhandene Datei
        // wird zum Überschreiben geöffnet, da kein Anhängen angefordert wird.
        // Übergeordnete Verzeichnisse werden dabei nicht neu angelegt.
        // try-with-resources schließt den Writer auch beim Verlassen des Blocks
        // durch eine Ausnahme. Ein zusätzlicher close()-Aufruf ist nicht nötig.
        try (FileWriter writer = new FileWriter(fileName)) {
            // Schreibt genau den übergebenen Text; ein Zeilenumbruch wird nicht
            // automatisch ergänzt. Schreibfehler werden über throws IOException
            // an die aufrufende Methode weitergegeben.
            writer.write(text);
        }
    }

    /**
     * Liest die Benutzereingaben und ruft die Schreibmethode auf.
     *
     * @param args wird in diesem Beispiel nicht verwendet
     */
    public static void main(String[] args) {

        // Verbindet den Scanner mit der Standardeingabe. Beim Verlassen des
        // Blocks wird auch System.in geschlossen. Danach sind in diesem
        // Programm keine weiteren Eingaben vorgesehen.
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Text eingeben: ");
            // Liest eine ganze Eingabezeile einschließlich ihrer Leerzeichen.
            String text = scanner.nextLine();

            System.out.print("Dateiname eingeben: ");
            // Liest den gewünschten Dateinamen oder Pfad als zweite Eingabe.
            String fileName = scanner.nextLine();

            try {
                // Übergibt beide Eingaben an die
                // zuvor definierte Schreibmethode.
                writeToFile(text, fileName);
                // Die Erfolgsmeldung erscheint erst, wenn writeToFile ohne
                // IOException zurückgekehrt ist, einschließlich des Schließens.
                System.out.println("Text erfolgreich gespeichert.");
            } catch (IOException exception) {
                // Behandelt z. B. einen nicht vorhandenen Zielordner oder
                // fehlende Schreibrechte und gibt die
                // Fehlermeldung auf der Konsole aus.
                System.out.println(
                    "Fehler beim Speichern: " + exception.getMessage()
                );
            }
        }
    }
}