/**
 * PART A: Factory Method Pattern
 * Concrete Product - Final Exam format.
 * Maximum security configurations, high-stakes definitive weight.
 */
public class FinalExam implements Exam {

    @Override
    public String getType() {
        return "Final Exam";
    }

    @Override
    public void displayInfo() {
        System.out.println("Type: Final Exam");
        System.out.println("Attempts: 1");
        System.out.println("Stakes: High (Maximum Security)");
    }
}
