/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Renders a True/False question to the console.
 */
public class TrueFalseRenderer implements QuestionRenderer {

    @Override
    public void render(Question q) {
        System.out.println("[True/False] " + q.getText());
        System.out.println("  Options: True / False");
        System.out.println("  Points: " + q.getPoints() + " | Difficulty: " + q.getDifficulty());
    }
}
