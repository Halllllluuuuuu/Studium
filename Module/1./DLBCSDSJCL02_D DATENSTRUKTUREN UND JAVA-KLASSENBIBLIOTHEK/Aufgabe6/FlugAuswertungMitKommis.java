// BufferedReader liest Text zeilenweise; IOException steht für E/A-Fehler.
// Files öffnet den Reader, Path beschreibt den Dateipfad. StandardCharsets
// stellt die Konstante für UTF-8 bereit. LocalDate und DateTimeParseException
// dienen der Datumsprüfung.
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Aufgabe 6: Flugdaten aus einer CSV-Datei lesen und einen Bericht erstellen.
 * Die Datei enthält die Spalten Flugnummer, Abflugort, Zielort und Flugdatum.
 *
 * Dieses Beispiel setzt ein vereinfachtes CSV-Format voraus:
 * keine Anführungszeichen sowie keine Kommas oder Zeilenumbrüche in Feldern.
 * Die Eingabedatei muss diese Voraussetzungen erfüllen.
 */
public class FlugAuswertung {

    /**
     * Liest und prüft die Datensätze und stellt die gültigen Flüge zusammen.
     * Fehlerhafte Datenzeilen werden gemeldet und übersprungen.
     *
     * @param fileName Pfad der CSV-Datei mit den Flugdaten
     * @return fertiger Flugbericht mit der Anzahl gültiger Flüge
     * @throws IOException bei E/A-Fehlern oder ungültiger Kopfzeile
     */
    public static String createReport(String fileName) throws IOException {
        // Der parameterlose Konstruktor startet mit einer Kapazität von 16
        // Zeichen. Der Inhalt ist anfangs leer; der Puffer wächst bei Bedarf.
        // StringBuffer ist für diese Aufgabe vorgesehen. Methoden wie append()
        // sind synchronisiert; hier wird das
        // Objekt nur im aktuellen Thread verwendet.
        StringBuffer report = new StringBuffer();
        // Zählt nur die Flüge, deren Daten alle folgenden Prüfungen bestehen.
        int flightCount = 0;

        // append() fügt die Überschrift an den veränderbaren Puffer an. Die
        // beiden Zeilenumbrüche trennen sie von den folgenden Flugdaten.
        report.append("Flugbericht\n\n");

        // Öffnet die Datei als UTF-8-Text. try-with-resources schließt den
        // Reader auch dann, wenn innerhalb des Blocks eine Ausnahme auftritt.
        // Zeilenweises Lesen vermeidet das Einlesen der gesamten CSV als
        // String. Der zusätzlich aufgebaute
        // Bericht bleibt trotzdem im Speicher.
        try (BufferedReader reader = Files.newBufferedReader(
                Path.of(fileName), StandardCharsets.UTF_8)) {

            // Liest zuerst die Kopfzeile; sie wird
            // nicht als Flugdatensatz verarbeitet.
            String header = reader.readLine();

            // Erwartet genau diese Spaltennamen in dieser Reihenfolge. Der
            // Vergleich mit der festen Zeichenfolge funktioniert auch, wenn
            // header bei einer leeren Datei null ist. Ein falscher oder
            // fehlender Kopf beendet hier die
            // Verarbeitung mit einer IOException.
            if (!"Flugnummer,Abflugort,Zielort,Flugdatum".equals(header)) {
                throw new IOException(
                    "Die CSV-Kopfzeile fehlt oder entspricht nicht dem Format."
                );
            }

            // Speichert jeweils die aktuell eingelesene Datenzeile.
            String line;
            // Die bereits gelesene Kopfzeile ist Zeile 1. Die Nummer wird für
            // verständliche Fehlermeldungen zur Eingabedatei verwendet.
            int lineNumber = 1;

            // Liest bis zum Dateiende; readLine() liefert dann null. Da das
            // Eingabeformat keine Zeilenumbrüche innerhalb eines Feldes
            // erlaubt, entspricht jede Datenzeile genau einem Datensatz.
            while ((line = reader.readLine()) != null) {
                // Zählt auch später übersprungene Zeilen mit, damit die Nummer
                // weiterhin mit der tatsächlichen Dateizeile übereinstimmt.
                lineNumber++;

                // Überspringt Leerzeilen und Zeilen, die nur aus den von trim()
                // entfernten Leer- oder Steuerzeichen bestehen. continue führt
                // zur nächsten Schleifenprüfung;
                // dort wird eine neue Zeile gelesen.
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Teilt die Datenzeile an den Kommas in einzelne Felder auf.
                // Das Limit -1 erhält auch leere Felder am Ende. Beispiel:
                // LH100,Berlin,Paris, ergibt vier Felder mit leerem Datum. CSV
                // mit Anführungszeichen oder Kommas innerhalb von Feldern
                // benötigt einen Parser, der diese CSV-Regeln berücksichtigt.
                String[] fields = line.split(",", -1);

                // Prüft die Feldanzahl vor dem Zugriff auf fields[0] bis
                // fields[3]. Eine abweichende Zeile wird gemeldet und nicht
                // weiterverarbeitet.
                if (fields.length != 4) {
                    System.out.println(
                        "Zeile " + lineNumber + ": Erwartet werden vier Felder."
                    );
                    continue;
                }

                // Ordnet die vier Felder den erwarteten Angaben zu. trim()
                // entfernt an den Rändern Zeichen bis einschließlich U+0020,
                // darunter Leerzeichen und Tabulatoren. Leerzeichen innerhalb
                // eines Ortsnamens wie New York bleiben erhalten.
                String flightNumber = fields[0].trim();
                String departure = fields[1].trim();
                String destination = fields[2].trim();
                String dateText = fields[3].trim();

                // matches() prüft die gesamte Flugnummer auf das
                // Beispielmuster: zwei Großbuchstaben, gefolgt von drei oder
                // vier Ziffern. Diese Regel deckt nicht alle realen Flugnummern
                // ab. Die übrigen Pflichtfelder dürfen nach trim() nicht leer
                // sein. Bei einem Fehler wird die
                // Zeile gemeldet und übersprungen.
                if (!flightNumber.matches("[A-Z]{2}\\d{3,4}")
                        || departure.isEmpty()
                        || destination.isEmpty()
                        || dateText.isEmpty()) {

                    System.out.println(
                        "Zeile " + lineNumber + ": Ungültige oder leere Felder."
                    );
                    continue;
                }

                // Enthält nach erfolgreicher Prüfung
                // das Datum als LocalDate-Objekt.
                LocalDate flightDate;

                try {
                    // Liest ein Datum im ISO-Format, z. B. 2026-11-30. Auch ein
                    // kalendarisch ungültiger Tag wird zurückgewiesen.
                    flightDate = LocalDate.parse(dateText);
                } catch (DateTimeParseException exception) {
                    // Ein ungültiges Datum betrifft hier nur diesen Datensatz.
                    // Die Fehlermeldung nennt seine
                    // Zeile; danach geht es weiter.
                    System.out.println(
                        "Zeile " + lineNumber + ": Ungültiges Flugdatum."
                    );
                    continue;
                }

                // Entnimmt die ersten beiden Zeichen als Airline-Kürzel. Der
                // Startindex 0 zählt mit, der Endindex 2 nicht. Die vorherige
                // Musterprüfung stellt die nötige Länge sicher.
                String airlineCode = flightNumber.substring(0, 2);

                // Fügt die geprüften Angaben zu einer Berichtszeile zusammen.
                // append() liefert den Puffer zurück, deshalb lassen sich die
                // Aufrufe verketten. LocalDate wird dabei als Datumstext
                // angehängt. Der abschließende
                // Zeilenumbruch trennt die einzelnen Flüge.
                report.append(flightNumber)
                      .append(" [")
                      .append(airlineCode)
                      .append("]: ")
                      .append(departure)
                      .append(" -> ")
                      .append(destination)
                      .append(" am ")
                      .append(flightDate)
                      .append('\n');

                // Erst nach allen Prüfungen und dem Anhängen wird dieser Flug
                // gezählt. Vorher übersprungene
                // Datensätze erhöhen den Zähler nicht.
                flightCount++;
            }
        }

        // Ergänzt nach dem Lesen die Gesamtzahl der übernommenen Flüge.
        report.append("\nGültige Flüge: ").append(flightCount);
        // toString() liefert den fertigen Bericht als unveränderlichen String.
        // Bei sehr großen Berichten wäre eine fortlaufende Ausgabe sinnvoll,
        // weil der Bericht hier vollständig im Speicher aufgebaut wird.
        return report.toString();
    }

    /**
     * Startet die Auswertung und gibt den Bericht oder eine Fehlermeldung aus.
     *
     * @param args optionaler CSV-Dateipfad als erstes Argument
     */
    public static void main(String[] args) {
        // Verwendet einen übergebenen Dateipfad, sonst fluege.csv im
        // Arbeitsverzeichnis des Programms.
        String fileName = args.length > 0 ? args[0] : "fluege.csv";

        try {
            // Lässt die Datei auswerten und
            // übernimmt den zurückgegebenen Bericht.
            String report = createReport(fileName);
            // Gibt den vollständigen Bericht auf der Konsole aus.
            System.out.println(report);
        } catch (IOException exception) {
            // Meldet übergreifende Fehler, z. B. eine nicht lesbare Datei oder
            // eine falsche Kopfzeile. Einzelne fehlerhafte Datenzeilen werden
            // bereits innerhalb von createReport behandelt.
            System.out.println(
                "Fehler beim Lesen: " + exception.getMessage()
            );
        }
    }
}