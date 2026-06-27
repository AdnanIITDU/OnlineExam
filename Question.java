/**
 * PART B: Abstract Factory Pattern
 * Abstract Product - represents a question entity with data attributes.
 */
public interface Question {
    String getType();
    int getPoints();
    String getDifficulty();
    String getText();
}
