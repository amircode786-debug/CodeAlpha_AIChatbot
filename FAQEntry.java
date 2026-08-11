import java.util.Set;
public class FAQEntry {
    private String question;
    private String answer;
    private Set<String> keywords;
 
    public FAQEntry(String question, String answer) {
        this.question = question;
        this.answer = answer;
        this.keywords = NLP.extractKeywords(question);
    }
 
    public String getQuestion() {
        return question;
    }
 
    public String getAnswer() {
        return answer;
    }
 
    public Set<String> getKeywords() {
        return keywords;
    }
}
 