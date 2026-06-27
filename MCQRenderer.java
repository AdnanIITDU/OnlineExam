/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Renders an MCQ question to the console.
 */
public class MCQRenderer implements QuestionRenderer {

    @Override
    public void render(Question q) {
        System.out.println("[MCQ] " + q.getText());
        System.out.println("  (A) Option A   (B) Option B   (C) Option C   (D) Option D");
        System.out.println("  Points: " + q.getPoints() + " | Difficulty: " + q.getDifficulty());
    }
}
