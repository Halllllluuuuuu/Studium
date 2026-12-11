# Dein Java-Code mit aufgabengerechten Kommentaren

Diese Fassung basiert auf deinen sechs hochgeladenen Java-Dateien. Die Programmanweisungen sind unverändert; die Kommentare erläutern den Ablauf und die Aufgabenanforderungen. Alle sechs Dateien wurden erfolgreich kompiliert.

Die Codeblöcke lassen sich einzeln kopieren. Übernimm jeweils den Inhalt innerhalb des Codeblocks in die passende Java-Datei oder den vorhandenen Anhang. Die Erläuterungen und Quellenbelege im Antworttext ergänzen weiterhin den Code.

| Aufgabe | Datei | Zuordnung im zuletzt geprüften Workbook |
|---|---|---|
| 1 | `DateiAnalyse.java` | Anhang A |
| 2 | `Main.java` | Anhang B |
| 3 | `WeatherStation.java` | Bisher kein eigener Anhang |
| 4 | `TextSuche.java` | Anhang C |
| 5 | `PaketBeispiele.java` | Anhang D |
| 6 | `FlugAuswertung.java` | Anhang E |

Für Aufgabe 3 ist deine vorhandene `WeatherStation.java` ebenfalls kommentiert. Daraus ergibt sich keine Pflicht, einen zusätzlichen Anhang anzulegen.

`//` erläutert einzelne Schritte. `/** ... */` dokumentiert Klassen oder Methoden; `@param`, `@return` und `@throws` erklären Parameter, Rückgabewerte und mögliche Ausnahmen.

## Aufgabe 1: Dateien und Verzeichnisse auswerten

Datei: `DateiAnalyse.java`

```java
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
```

## Aufgabe 2: Text in eine Datei schreiben

Datei: `Main.java`

```java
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
```

## Aufgabe 3: Benennungsregeln veranschaulichen

Datei: `WeatherStation.java`

```java
// Aufgabe 3: Zeigt fünf Benennungsregeln anhand von Vorher-Nachher-Beispielen.
// Die Regeln verbessern die Lesbarkeit; die alten Namen sind nicht allein wegen
// ihrer Schreibweise automatisch ungültiger Java-Code. 1. Paketnamen bestehen
// aus kleingeschriebenen Bestandteilen.
// Vorher: package de.beispiel.WetterDaten;
package de.beispiel.wetterdaten;

// 2. Klassennamen beginnen groß; weitere Wörter beginnen ebenfalls groß. Die
// Datei heißt deshalb passend zur öffentlichen Klasse WeatherStation.java.
// Vorher: class weatherstation {}
public class WeatherStation {

    // 3. Diese Klassenkonstante wird in Großbuchstaben mit Unterstrichen
    // benannt. static ordnet sie der Klasse
    // zu; final verhindert eine neue Zuweisung.
    // Vorher: static final int maxRetryCount = 3;
    static final int MAX_RETRY_COUNT = 3;

    // 4. Methoden beginnen klein und sollen ihre Tätigkeit verständlich
    // benennen. Beide Namen beginnen bereits klein. calculateAverage ist
    // genauer, weil der Name die Berechnung eines Mittelwerts beschreibt.
    // Vorher: operation(firstValue, secondValue);
    /**
     * Berechnet den arithmetischen Mittelwert zweier Messwerte.
     *
     * @param firstValue erster Messwert
     * @param secondValue zweiter Messwert
     * @return Mittelwert der beiden übergebenen Werte
     */
    static double calculateAverage(double firstValue, double secondValue) {
        // Addiert beide Messwerte und teilt die Summe durch zwei.
        return (firstValue + secondValue) / 2.0;
    }

    /**
     * Führt die Benennungsbeispiele mit festen Werten aus.
     *
     * @param args wird in diesem Beispiel nicht verwendet
     */
    public static void main(String[] args) {

        // 5. Variablennamen sollen den Inhalt erkennen lassen.
        // temperatureInCelsius nennt die Messgröße und ihre Einheit. Die
        // Schreibweise beginnt klein; weitere Wörter beginnen groß.
        // Vorher: double x = 18.5;
        double temperatureInCelsius = 18.5;

        // Zwei Beispielwerte für den Aufruf der benannten Berechnungsmethode.
        double firstValue = 18.0;
        double secondValue = 20.0;
        // Übergibt beide Werte und speichert das Ergebnis 19.0 in average.
        double average = calculateAverage(firstValue, secondValue);

        // Gibt die Beispielwerte aus, damit die verwendeten Namen und der
        // Methodenaufruf in einem ausführbaren Programm sichtbar werden.
        System.out.println(
            "Temperatur in Celsius: " + temperatureInCelsius
        );
        System.out.println("Mittelwert: " + average);
        System.out.println(
            "Maximale Wiederholungsversuche: " + MAX_RETRY_COUNT
        );
    }
}
```

## Aufgabe 4: Teilstrings suchen und vergleichen

Datei: `TextSuche.java`

```java
// Scanner liest den Suchtext ein. Pattern beschreibt ein Suchmuster; Matcher
// wendet es auf das Dokument an und liefert die Treffer.
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Aufgabe 4: Teilstrings suchen und vergleichen.
 * Die Konsolenanwendung zeigt die Suchlogik für einen Texteditor:
 * einfache Suche, Mustersuche und Vergleich eines ausgewählten Teilstrings.
 */
public class TextSuche {

    /**
     * Gibt alle Fundstellen eines Suchtexts und ihre Anzahl aus.
     * Auch überlappende Treffer werden berücksichtigt.
     *
     * @param text der zu durchsuchende Text
     * @param searchText die gesuchte Zeichenfolge
     */
    public static void findOccurrences(String text, String searchText) {
        // Eine leere Eingabe wird abgewiesen, bevor die Suche beginnt. return
        // beendet hier nur diese Methode, nicht das gesamte Programm.
        if (searchText.isEmpty()) {
            System.out.println("Bitte einen nicht leeren Suchtext eingeben.");
            return;
        }

        // contains() liefert true oder false, aber keine Trefferposition. Diese
        // Suche unterscheidet Groß- und Kleinschreibung.
        System.out.println("Enthalten: " + text.contains(searchText));

        // indexOf() liefert den ersten passenden Index oder -1 ohne Treffer.
        // Die Positionen beginnen bei 0; count zählt die gefundenen Vorkommen.
        int position = text.indexOf(searchText);
        int count = 0;

        // Verarbeitet Treffer, bis indexOf() keinen weiteren mehr findet. Jede
        // Fundstelle wird ausgegeben und genau einmal gezählt.
        while (position != -1) {
            System.out.println("Treffer an Position: " + position);
            count++;

            // Startet eine Position nach dem letzten Treffer. Dadurch werden
            // Überlappungen mitgefunden: "aa" in "aaa" liegt bei 0 und 1.
            // Ein Sprung um die ganze Suchtextlänge würde sie auslassen.
            position = text.indexOf(searchText, position + 1);
        }

        // Ohne Treffer bleibt count bei 0. Die Methode gibt die Ergebnisse auf
        // der Konsole aus und hat wegen void keinen Rückgabewert.
        System.out.println("Anzahl der Treffer: " + count);
    }

    /**
     * Führt die Such- und Vergleichsbeispiele am selben Dokument aus.
     *
     * @param args wird in diesem Beispiel nicht verwendet
     */
    public static void main(String[] args) {
        // Dieses feste Beispiel steht für den Inhalt eines Textdokuments. Die
        // unterschiedlichen Schreibweisen erlauben den Vergleich zwischen einer
        // normalen Suche und der Mustersuche.
        String document =
            "Flug LH123 nach Berlin. Flug LH456 nach London. "
            + "Notiz: lh789 ist verspätet.";

        System.out.println("Dokument: " + document);

        // Liest den Suchtext als vollständige Zeile und startet die einfache
        // Suche. Danach werden Scanner und System.in geschlossen; die weiteren
        // Beispiele benötigen keine zusätzliche Eingabe.
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Suchtext: ");
            String searchText = scanner.nextLine();
            findOccurrences(document, searchText);
        }

        // Das Muster sucht LH mit drei oder vier Ziffern zwischen Wortgrenzen.
        // Im Java-String muss jeder Backslash verdoppelt werden.
        // CASE_INSENSITIVE erlaubt hier auch die Schreibweise lh. Dies ist ein
        // Beispielmuster, keine Prüfung aller möglichen Flugnummern.
        Pattern pattern = Pattern.compile(
            "\\bLH\\d{3,4}\\b",
            Pattern.CASE_INSENSITIVE
        );

        // Verknüpft das vorbereitete Suchmuster mit dem Beispieltext.
        Matcher matcher = pattern.matcher(document);

        System.out.println("\nFlugnummern nach Suchmuster:");

        // find() geht zum nächsten passenden Treffer. group() liefert dessen
        // Text und start() seinen Anfangsindex. Hier
        // werden LH123, LH456 und lh789 gefunden.
        while (matcher.find()) {
            System.out.println(
                matcher.group() + " an Position " + matcher.start()
            );
        }

        // Entnimmt LH123: Startindex 5 ist eingeschlossen, Endindex 10 nicht.
        // Die festen Indizes passen nur zu diesem Beispieltext.
        String selection = document.substring(5, 10);

        System.out.println("\nAusgewählter Teilstring: " + selection);
        // equals() vergleicht den Inhalt mit Groß- und Kleinschreibung. LH123
        // und lh123 sind damit verschieden: false.
        System.out.println(
            "equals(\"lh123\"): " + selection.equals("lh123")
        );
        // equalsIgnoreCase() ignoriert den Unterschied zwischen LH und lh. Für
        // diese beiden Zeichenfolgen ergibt der Vergleich true.
        System.out.println(
            "equalsIgnoreCase(\"lh123\"): "
            + selection.equalsIgnoreCase("lh123")
        );
        // startsWith() prüft den Anfang. LH123 beginnt mit LH: true.
        System.out.println(
            "startsWith(\"LH\"): " + selection.startsWith("LH")
        );
        // endsWith() prüft das Ende. LH123 endet mit 123: true.
        System.out.println(
            "endsWith(\"123\"): " + selection.endsWith("123")
        );
    }
}
```

## Aufgabe 5: Drei Pakete anhand von Beispielen

Datei: `PaketBeispiele.java`

```java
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
```

## Aufgabe 6: CSV-Flugdaten lesen und einen Bericht erstellen

Datei: `FlugAuswertung.java`

```java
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
```
