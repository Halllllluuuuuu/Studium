// File beschreibt Datei- und Verzeichnispfade; IOException meldet E/A-Fehler.
// Files wird hier zusätzlich zum Erkennen symbolischer Links verwendet.
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

/**
 * Aufgabe 1: Dateien eines Verzeichnisses auflisten, ihre Größen
 * summieren und die Größe einschließlich der Unterordner berechnen.
 * Die gefundenen symbolischen Links werden dabei übersprungen.
 */
public class DateiAnalyse {

    /**
     * Liest die direkten Einträge eines Verzeichnisses.
     *
     * @param directory das zu lesende Verzeichnis
     * @return die darin enthaltenen Dateien und Unterordner
     * @throws IOException wenn der Pfad kein Verzeichnis ist oder
     * das Einlesen der Verzeichniseinträge fehlschlägt
     */
    private static File[] readEntries(File directory) throws IOException {
        // Zuerst prüfen, ob der angegebene Pfad ein Verzeichnis bezeichnet. Bei
        // einem ungültigen Pfad wird die
        // Verarbeitung mit einer Ausnahme beendet.
        if (!directory.isDirectory()) {
            throw new IOException(
                "Kein gültiges Verzeichnis: " + directory.getPath()
            );
        }

        // Liefert die direkten Einträge als File-Array, also Dateien und
        // Unterordner. Ein leerer Ordner ergibt ein leeres Array.
        File[] entries = directory.listFiles();

        // Bei einem Lesefehler kann listFiles() null zurückgeben. Die Prüfung
        // verhindert, dass die spätere Schleife auf null zugreift.
        if (entries == null) {
            throw new IOException(
                "Verzeichnis nicht lesbar: " + directory.getPath()
            );
        }

        // Die aufrufende Methode erhält die eingelesenen Verzeichniseinträge.
        return entries;
    }

    /**
     * Gibt die Namen der regulären Dateien direkt im Verzeichnis aus.
     *
     * @param directoryPath Pfad des auszuwertenden Verzeichnisses
     * @throws IOException wenn dessen Einträge nicht gelesen werden können
     */
    public static void listFiles(String directoryPath) throws IOException {
        // Erzeugt aus dem übergebenen String ein Pfadobjekt und besucht jeden
        // Eintrag. Nur reguläre Dateien werden ausgegeben; Unterordner und
        // Links entfallen. isFile() kann einem Link folgen, daher wird dieser
        // vorher ausgeschlossen. getName() liefert nur den Namen ohne den
        // übergeordneten Pfad.
        for (File entry : readEntries(new File(directoryPath))) {
            if (!Files.isSymbolicLink(entry.toPath()) && entry.isFile()) {
                System.out.println(entry.getName());
            }
        }
    }

    /**
     * Gibt die Einzelgrößen aus und summiert die direkt enthaltenen Dateien.
     * Unterverzeichnisse werden in dieser Methode nicht durchlaufen.
     *
     * @param directoryPath Pfad des auszuwertenden Verzeichnisses
     * @return Summe der Dateigrößen in Bytes
     * @throws IOException wenn dessen Einträge nicht gelesen werden können
     */
    public static long calculateDirectSize(String directoryPath)
            throws IOException {

        // Die Summe beginnt bei 0. long erlaubt auch Werte oberhalb des
        // int-Bereichs. Wie beim Auflisten zählen hier nur direkte Dateien ohne
        // symbolische Links.
        long totalSize = 0;

        for (File entry : readEntries(new File(directoryPath))) {
            if (!Files.isSymbolicLink(entry.toPath()) && entry.isFile()) {
                // length() liefert die Dateigröße in Bytes. 0 kann auch
                // bedeuten, dass die Datei inzwischen nicht mehr existiert. Der
                // Wert allein unterscheidet diesen
                // Fall nicht von einer leeren Datei.
                long size = entry.length();
                // Gibt den Namen mit der Einzelgröße
                // aus und addiert sie zur Summe.
                System.out.println(entry.getName() + ": " + size + " Bytes");
                totalSize += size;
            }
        }

        // Gibt die Summe zurück, damit main sie auf der Konsole ausgeben kann.
        return totalSize;
    }

    /**
     * Berechnet die Gesamtgröße rekursiv einschließlich der Unterordner.
     *
     * @param directory das aktuelle Verzeichnis der Berechnung
     * @return Summe der erfassten Dateigrößen in Bytes
     * @throws IOException wenn Verzeichniseinträge nicht gelesen werden können
     */
    public static long calculateTotalSize(File directory)
            throws IOException {

        long totalSize = 0;

        // Liest die Einträge des aktuellen Ordners. Jeder rekursive Aufruf
        // arbeitet mit seinem eigenen totalSize-Wert.
        for (File entry : readEntries(directory)) {
            // Gefundene symbolische Links werden übersprungen. So werden keine
            // Link-Zyklen verfolgt und Linkziele nicht zusätzlich mitgezählt.
            // continue setzt die Schleife mit dem nächsten Eintrag fort.
            if (Files.isSymbolicLink(entry.toPath())) {
                continue;
            }

            if (entry.isDirectory()) {
                // Rekursiver Aufruf: Ermittelt zunächst die Größe des
                // Unterordners und addiert dessen Ergebnis zur Summe des
                // aktuellen Ordners.
                totalSize += calculateTotalSize(entry);
            } else if (entry.isFile()) {
                // Bei einer regulären Datei wird ihre Größe direkt addiert.
                totalSize += entry.length();
            }
        }

        // Liefert die Summe der Dateien und aller durchlaufenen Unterordner.
        // Ein Ordner ohne passende Einträge trägt 0 Bytes zur Summe bei.
        return totalSize;
    }

    /**
     * Führt die drei Teilschritte nacheinander aus.
     *
     * @param args optionaler Verzeichnispfad als erstes Argument
     */
    public static void main(String[] args) {
        // Verwendet den ersten Aufrufparameter als Verzeichnispfad. Ohne
        // Parameter wird der relative Pfad "testdaten" verwendet; er bezieht
        // sich auf das Arbeitsverzeichnis des Programms.
        String directoryPath = args.length > 0 ? args[0] : "testdaten";

        try {
            // Schritt 1: Namen der direkt enthaltenen Dateien ausgeben.
            System.out.println("Dateien direkt im Verzeichnis:");
            listFiles(directoryPath);

            // Schritt 2: Einzelgrößen ermitteln und die direkte Summe ausgeben.
            System.out.println("\nEinzelgrößen:");
            long directSize = calculateDirectSize(directoryPath);
            System.out.println("Summe direkt: " + directSize + " Bytes");

            // Schritt 3: Die Gesamtgröße
            // einschließlich der Unterordner berechnen.
            long totalSize = calculateTotalSize(new File(directoryPath));
            System.out.println(
                "Summe mit Unterverzeichnissen: " + totalSize + " Bytes"
            );
        } catch (IOException exception) {
            // Fängt die weitergegebenen E/A-Fehler ab und zeigt die Ursache an.
            // Ein nicht lesbarer Unterordner
            // beendet hier die gesamte Berechnung.
            System.out.println("Fehler: " + exception.getMessage());
        }
    }
}