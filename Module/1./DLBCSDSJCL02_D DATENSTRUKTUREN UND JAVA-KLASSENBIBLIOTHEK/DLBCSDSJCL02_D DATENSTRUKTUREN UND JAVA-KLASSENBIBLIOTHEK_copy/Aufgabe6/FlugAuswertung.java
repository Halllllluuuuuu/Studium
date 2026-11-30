import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class FlugAuswertung {

    public static String createReport(String fileName) throws IOException {
        StringBuffer report = new StringBuffer();
        int flightCount = 0;

        report.append("Flugbericht\n\n");

        try (BufferedReader reader = Files.newBufferedReader(
                Path.of(fileName), StandardCharsets.UTF_8)) {

            String header = reader.readLine();

            if (!"Flugnummer,Abflugort,Zielort,Flugdatum".equals(header)) {
                throw new IOException(
                    "Die CSV-Kopfzeile fehlt oder entspricht nicht dem Format."
                );
            }

            String line;
            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] fields = line.split(",", -1);

                if (fields.length != 4) {
                    System.out.println(
                        "Zeile " + lineNumber + ": Erwartet werden vier Felder."
                    );
                    continue;
                }

                String flightNumber = fields[0].trim();
                String departure = fields[1].trim();
                String destination = fields[2].trim();
                String dateText = fields[3].trim();

                if (!flightNumber.matches("[A-Z]{2}\\d{3,4}")
                        || departure.isEmpty()
                        || destination.isEmpty()
                        || dateText.isEmpty()) {

                    System.out.println(
                        "Zeile " + lineNumber + ": Ungültige oder leere Felder."
                    );
                    continue;
                }

                LocalDate flightDate;

                try {
                    flightDate = LocalDate.parse(dateText);
                } catch (DateTimeParseException exception) {
                    System.out.println(
                        "Zeile " + lineNumber + ": Ungültiges Flugdatum."
                    );
                    continue;
                }

                String airlineCode = flightNumber.substring(0, 2);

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

                flightCount++;
            }
        }

        report.append("\nGültige Flüge: ").append(flightCount);
        return report.toString();
    }

    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "fluege.csv";

        try {
            String report = createReport(fileName);
            System.out.println(report);
        } catch (IOException exception) {
            System.out.println(
                "Fehler beim Lesen: " + exception.getMessage()
            );
        }
    }
}