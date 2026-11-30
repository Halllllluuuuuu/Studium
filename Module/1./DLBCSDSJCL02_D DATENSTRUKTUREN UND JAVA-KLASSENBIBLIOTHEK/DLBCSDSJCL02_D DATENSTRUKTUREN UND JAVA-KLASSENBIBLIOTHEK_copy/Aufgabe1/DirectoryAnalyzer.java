import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class DirectoryAnalyzer {
    private static File[] readEntries(File directory) throws IOException {
        if (!directory.isDirectory()) {
            throw new IOException("Kein Verzeichnis: " + directory);
        }
        File[] entries = directory.listFiles();
        if (entries == null) {
            throw new IOException("Verzeichnis nicht lesbar: " + directory);
        }
        return entries;
    }

    public static void listFiles(String path) throws IOException {
        for (File entry : readEntries(new File(path))) {
            if (Files.isSymbolicLink(entry.toPath())) continue;
            if (entry.isFile()) {
                System.out.println(entry.getName());
            }
        }
    }

    public static long calculateDirectSize(String path) throws IOException {
        long totalSize = 0;
        for (File entry : readEntries(new File(path))) {
            if (Files.isSymbolicLink(entry.toPath())) continue;
            if (entry.isFile()) {
                long size = entry.length();
                System.out.println(entry.getName() + ": " + size + " Bytes");
                totalSize += size;
            }
        }
        return totalSize;
    }

    public static long calculateTotalSize(String path) throws IOException {
        long totalSize = 0;
        for (File entry : readEntries(new File(path))) {
            if (Files.isSymbolicLink(entry.toPath())) continue;
            if (entry.isFile()) {
                totalSize += entry.length();
            } else if (entry.isDirectory()) {
                totalSize += calculateTotalSize(entry.getPath());
            }
        }
        return totalSize;
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Bitte den Verzeichnispfad angeben.");
            return;
        }
        try {
            listFiles(args[0]);
            long directSize = calculateDirectSize(args[0]);
            System.out.println("Direkte Summe: " + directSize + " Bytes");
            long totalSize = calculateTotalSize(args[0]);
            System.out.println("Rekursive Summe: " + totalSize + " Bytes");
        } catch (IOException exception) {
            System.err.println("Lesefehler: " + exception.getMessage());
        }
    }
}
