/**
 * PART A: Factory Method Pattern
 * Concrete Product - Midterm Exam format.
 * Single attempt, strict time limits, comprehensive configurations.
 */
public class MidtermExam implements Exam {

    @Override
    public String getType() {
        return "Midterm Exam";
    }

    @Override
    public void displayInfo() {
        System.out.println("Type: Midterm Exam");
        System.out.println("Attempts: 1");
        System.out.println("Stakes: Medium-High");
    }
}
