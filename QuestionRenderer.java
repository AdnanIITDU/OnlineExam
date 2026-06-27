/**
 * PART B: Abstract Factory Pattern
 * Abstract Product - renders/displays a question to the console or UI.
 */
public interface QuestionRenderer {
    void render(Question q);
}
