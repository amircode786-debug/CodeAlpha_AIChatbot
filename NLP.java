import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
 
public class NLP {
 
    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
            "a", "an", "the", "is", "are", "am", "was", "were", "do", "does",
            "did", "can", "could", "will", "would", "should", "i", "you", "he",
            "she", "it", "we", "they", "to", "of", "for", "in", "on", "at",
            "and", "or", "what", "how", "your", "my", "me", "please", "tell"
    ));
 
    public static Set<String> extractKeywords(String sentence) {
 
        Set<String> keywords = new HashSet<>();
 
        String cleaned = sentence.toLowerCase().replaceAll("[^a-z0-9 ]", "");
        String[] words = cleaned.split("\\s+");
 
        for (String word : words) {
            if (!word.isEmpty() && !STOP_WORDS.contains(word)) {
                keywords.add(word);
            }
        }
 
        return keywords;
    }
 
    public static double similarity(Set<String> userWords, Set<String> faqWords) {
 
        if (userWords.isEmpty() || faqWords.isEmpty()) {
            return 0.0;
        }
 
        int matchCount = 0;
        for (String word : userWords) {
            if (faqWords.contains(word)) {
                matchCount++;
            }
        }
 
        Set<String> union = new HashSet<>(userWords);
        union.addAll(faqWords);
 
        return (double) matchCount / union.size();
    }
}
 