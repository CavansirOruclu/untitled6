package Task3;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String text = "mən proqramlaşdırma öyrənirəm çünki proqramlaşdırma çox maraqlıdır";
        Map<String, Integer> wordCount = new HashMap<>();

        String[] words = text.split("\\s+");

        for (String word : words) {
            if (wordCount.containsKey(word)) {
                wordCount.put(word, wordCount.get(word) + 1);
            } else {
                wordCount.put(word, 1);
            }
        }
        System.out.println("Sözlərin təkrarlanma sayı:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
