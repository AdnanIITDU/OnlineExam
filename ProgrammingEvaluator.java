/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Evaluates a Programming answer using keyword heuristic.
 * (In a real system this would sandbox-execute the code against test cases.)
 */
public class ProgrammingEvaluator implements QuestionEvaluator {

    @Override
    public int evaluate(Question q, String answer) {
        if (q instanceof ProgrammingQuestion pq) {
            // Simple heuristic: check if the expected keyword/pattern is present
            if (answer.contains(pq.getExpectedKeyword())) {
                return pq.getPoints();
            }
        }
        return 0;
    }
}
