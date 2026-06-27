/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Evaluates an MCQ answer and returns score.
 */
public class MCQEvaluator implements QuestionEvaluator {

    @Override
    public int evaluate(Question q, String answer) {
        if (q instanceof MCQQuestion mcq) {
            if (mcq.getCorrectAnswer().equalsIgnoreCase(answer.trim())) {
                return mcq.getPoints();
            }
        }
        return 0;
    }
}
