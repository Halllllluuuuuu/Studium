import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextSuche {

    public static void findOccurrences(String text, String searchText) {
        if (searchText.isEmpty()) {
            System.out.println("Bitte einen nicht leeren Suchtext eingeben.");
            return;
        }

        System.out.println("Enthalten: " + text.contains(searchText));

        int position = text.indexOf(searchText);
        int count = 0;

        while (position != -1) {
            System.out.println("Treffer an Position: " + position);
            count++;

            // Auch überlappende Treffer werden gefunden.
            position = text.indexOf(searchText, position + 1);
        }

        System.out.println("Anzahl der Treffer: " + count);
    }

    public static void main(String[] args) {
        String document =
            "Flug LH123 nach Berlin. Flug LH456 nach London. "
            + "Notiz: lh789 ist verspätet.";

        System.out.println("Dokument: " + document);

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Suchtext: ");
            String searchText = scanner.nextLine();
            findOccurrences(document, searchText);
        }

        Pattern pattern = Pattern.compile(
            "\\bLH\\d{3,4}\\b",
            Pattern.CASE_INSENSITIVE
        );

        Matcher matcher = pattern.matcher(document);

        System.out.println("\nFlugnummern nach Suchmuster:");

        while (matcher.find()) {
            System.out.println(
                matcher.group() + " an Position " + matcher.start()
            );
        }

        String selection = document.substring(5, 10);

        System.out.println("\nAusgewählter Teilstring: " + selection);
        System.out.println(
            "equals(\"lh123\"): " + selection.equals("lh123")
        );
        System.out.println(
            "equalsIgnoreCase(\"lh123\"): "
            + selection.equalsIgnoreCase("lh123")
        );
        System.out.println(
            "startsWith(\"LH\"): " + selection.startsWith("LH")
        );
        System.out.println(
            "endsWith(\"123\"): " + selection.endsWith("123")
        );
    }
}