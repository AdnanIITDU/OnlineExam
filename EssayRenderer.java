/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Renders an Essay question to the console.
 */
public class EssayRenderer implements QuestionRenderer {

    @Override
    public void render(Question q) {
        EssayQuestion eq = (EssayQuestion) q;
        System.out.println("[Essay] " + q.getText());
        System.out.println("  Write a detailed response (min " + eq.getMinWordCount() + " words).");
        System.out.println("  Points: " + q.getPoints() + " | Difficulty: " + q.getDifficulty());
    }
}
