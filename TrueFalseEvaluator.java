/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Evaluates a True/False answer and returns score.
 */
public class TrueFalseEvaluator implements QuestionEvaluator {

    @Override
    public int evaluate(Question q, String answer) {
        if (q instanceof TrueFalseQuestion tfq) {
            boolean studentAnswer = answer.trim().equalsIgnoreCase("true");
            if (studentAnswer == tfq.getCorrectAnswer()) {
                return tfq.getPoints();
            }
        }
        return 0;
    }
}
