import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextSearch {
    public static int findOccurrences(String text, String query) {
        if (query.isEmpty()) {
            System.out.println("Der Suchtext darf nicht leer sein.");
            return 0;
        }
        int count = 0;
        for (int pos = text.indexOf(query); pos >= 0;
                pos = text.indexOf(query, pos + 1)) {
            System.out.println("Treffer bei Index " + pos);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        String text = "Flug LH123 nach Berlin. Flug LH456 nach Rom. "
                + "lh789 nach Madrid.";
        String query = args.length == 0 ? "Flug" : args[0];
        System.out.println("Trefferzahl: " + findOccurrences(text, query));
        System.out.println("Paris enthalten: " + text.contains("Paris"));

        Pattern pattern = Pattern.compile(
                "\\bLH\\d{3,4}\\b", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            System.out.println(matcher.group() + " bei " + matcher.start());
        }

        String part = text.substring(5, 10);
        System.out.println("Teilstring: " + part);
        System.out.println("equals: " + part.equals("lh123"));
        System.out.println("equalsIgnoreCase: " + part.equalsIgnoreCase("lh123"));
        System.out.println("startsWith: " + part.startsWith("LH"));
        System.out.println("endsWith: " + part.endsWith("123"));
    }
}
