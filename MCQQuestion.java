/**
 * PART B: Abstract Factory Pattern
 * Concrete Product - Multiple Choice Question entity.
 */
public class MCQQuestion implements Question {

    private final String text;
    private final int points;
    private final String difficulty;
    private final String correctAnswer;

    public MCQQuestion(String text, int points, String difficulty, String correctAnswer) {
        this.text = text;
        this.points = points;
        this.difficulty = difficulty;
        this.correctAnswer = correctAnswer;
    }

    @Override
    public String getType() {
        return "MCQ";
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

    public String getCorrectAnswer() {
        return correctAnswer;
    }
}
