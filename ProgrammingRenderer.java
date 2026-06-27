/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Renders a Programming question to the console.
 */
public class ProgrammingRenderer implements QuestionRenderer {

    @Override
    public void render(Question q) {
        ProgrammingQuestion pq = (ProgrammingQuestion) q;
        System.out.println("[Programming - " + pq.getLanguage() + "] " + q.getText());
        System.out.println("  Write your solution in " + pq.getLanguage() + ".");
        System.out.println("  Points: " + q.getPoints() + " | Difficulty: " + q.getDifficulty());
    }
}
