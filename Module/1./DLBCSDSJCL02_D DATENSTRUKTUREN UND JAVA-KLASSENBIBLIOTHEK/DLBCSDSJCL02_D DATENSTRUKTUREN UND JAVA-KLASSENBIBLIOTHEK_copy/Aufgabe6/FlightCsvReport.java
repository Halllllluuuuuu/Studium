import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class FlightCsvReport {
    private static final String HEADER =
            "Flugnummer,Abflugort,Zielort,Flugdatum";

    public static String createReport(String fileName) throws IOException {
        StringBuffer report = new StringBuffer();
        int validCount = 0;
        try (BufferedReader reader = Files.newBufferedReader(
                Path.of(fileName), StandardCharsets.UTF_8)) {
            if (!HEADER.equals(reader.readLine())) {
                throw new IOException("Unerwartete oder fehlende Kopfzeile.");
            }
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;
                if (line.indexOf('"') >= 0) {
                    warn(lineNumber, "Anfuehrungszeichen nicht unterstuetzt.");
                    continue;
                }
                String[] fields = line.split(",", -1);
                if (fields.length != 4) {
                    warn(lineNumber, "Es werden vier Felder erwartet.");
                    continue;
                }
                boolean empty = false;
                for (int i = 0; i < fields.length; i++) {
                    fields[i] = fields[i].trim();
                    if (fields[i].isEmpty()) empty = true;
                }
                if (empty || !fields[0].matches("[A-Z]{2}\\d{3,4}")) {
                    warn(lineNumber, "Pflichtfeld oder Flugnummer ungueltig.");
                    continue;
                }
                String flightNumber = fields[0];
                String departure = fields[1];
                String destination = fields[2];
                try {
                    LocalDate date = LocalDate.parse(fields[3]);
                    String airline = flightNumber.substring(0, 2);
                    report.append(flightNumber).append(" (")
                            .append(airline).append("): ")
                            .append(departure).append(" -> ")
                            .append(destination).append(" am ")
                            .append(date).append('\n');
                    validCount++;
                } catch (DateTimeParseException exception) {
                    warn(lineNumber, "Ungueltiges Flugdatum.");
                }
            }
        }
        return report.append("Gueltige Fluege: ")
                .append(validCount).toString();
    }

    private static void warn(int lineNumber, String reason) {
        System.err.println("Zeile " + lineNumber + " uebersprungen: " + reason);
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Bitte den CSV-Dateipfad angeben.");
            return;
        }
        try {
            System.out.println(createReport(args[0]));
        } catch (IOException exception) {
            System.err.println("Lesefehler: " + exception.getMessage());
        }
    }
}
