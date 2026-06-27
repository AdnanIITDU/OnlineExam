/**
 * PART A: Factory Method Pattern
 * Concrete Product - Practice Quiz exam format.
 * Unlimited attempts, low stakes, short duration, casual rules.
 */
public class PracticeQuiz implements Exam {

    @Override
    public String getType() {
        return "Practice Quiz";
    }

    @Override
    public void displayInfo() {
        System.out.println("Type: Practice Quiz");
        System.out.println("Attempts: Unlimited");
        System.out.println("Stakes: Low");
    }
}
