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