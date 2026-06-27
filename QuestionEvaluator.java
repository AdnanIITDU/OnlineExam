/**
 * PART B: Abstract Factory Pattern
 * Abstract Product - evaluates a student's answer and returns a score.
 */
public interface QuestionEvaluator {
    int evaluate(Question q, String answer);
}
