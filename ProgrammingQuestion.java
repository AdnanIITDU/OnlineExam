/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Programming/Code Challenge Question entity.
 */
public class ProgrammingQuestion implements Question {

    private final String text;
    private final int points;
    private final String difficulty;
    private final String language;
    private final String expectedKeyword;

    public ProgrammingQuestion(String text, int points, String difficulty,
                                String language, String expectedKeyword) {
        this.text = text;
        this.points = points;
        this.difficulty = difficulty;
        this.language = language;
        this.expectedKeyword = expectedKeyword;
    }

    @Override
    public String getType() {
        return "Programming";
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

    public String getLanguage() {
        return language;
    }

    public String getExpectedKeyword() {
        return expectedKeyword;
    }
}
