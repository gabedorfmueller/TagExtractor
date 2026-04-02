import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.regex.Pattern;

public class TagExtractor {

    // Regex to keep only letters
    private static final Pattern LETTERS_ONLY = Pattern.compile("[^a-zA-Z]");

    public static Map<String, Integer> processFiles(File textFile, File stopWordFile) throws IOException {
        Set<String> stopWords = loadStopWords(stopWordFile);
        return extractFrequencies(textFile, stopWords);
    }

    private static Set<String> loadStopWords(File stopWordFile) throws IOException {
        Set<String> stopWords = new HashSet<>();

        try (Scanner sc = new Scanner(stopWordFile)) {
            while (sc.hasNextLine()) {
                String word = sc.nextLine().trim().toLowerCase();
                if (!word.isEmpty()) {
                    stopWords.add(word);
                }
            }
        }

        return stopWords;
    }

    private static Map<String, Integer> extractFrequencies(File textFile, Set<String> stopWords) throws IOException {
        Map<String, Integer> freqMap = new TreeMap<>();

        try (Scanner sc = new Scanner(textFile)) {
            while (sc.hasNext()) {
                String raw = sc.next();

                // Remove non-letter characters
                String cleaned = LETTERS_ONLY.matcher(raw).replaceAll("").toLowerCase();

                if (cleaned.isEmpty()) {
                    continue;
                }

                // Skip stop words
                if (stopWords.contains(cleaned)) {
                    continue;
                }

                // Count frequency
                freqMap.put(cleaned, freqMap.getOrDefault(cleaned, 0) + 1);
            }
        }

        return freqMap;
    }
}