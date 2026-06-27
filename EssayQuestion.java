/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Essay Question entity.
 */
public class EssayQuestion implements Question {

    private final String text;
    private final int points;
    private final String difficulty;
    private final int minWordCount;

    public EssayQuestion(String text, int points, String difficulty, int minWordCount) {
        this.text = text;
        this.points = points;
        this.difficulty = difficulty;
        this.minWordCount = minWordCount;
    }

    @Override
    public String getType() {
        return "Essay";
    }

    @Override
    public int getPoints() {
        return points;
    }

    @Override
    public String getDifficulty() {
        return difficulty;
    }

    @Override
    public String getText() {
        return text;
    }

    public int getMinWordCount() {
        return minWordCount;
    }
}
