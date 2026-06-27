/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Evaluates an Essay answer based on word count heuristic.
 * (In a real system this would involve NLP or manual grading.)
 */
public class EssayEvaluator implements QuestionEvaluator {

    @Override
    public int evaluate(Question q, String answer) {
        if (q instanceof EssayQuestion eq) {
            String[] words = answer.trim().split("\\s+");
            int wordCount = words.length;
            if (wordCount >= eq.getMinWordCount()) {
                return eq.getPoints(); // Full marks if minimum word count met
            } else {
                // Partial credit proportional to words written
                return (int) ((wordCount / (double) eq.getMinWordCount()) * eq.getPoints());
            }
        }
        return 0;
    }
}
