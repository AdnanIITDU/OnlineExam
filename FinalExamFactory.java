/**
 * PART A: Factory Method Pattern
 * Concrete Creator - produces FinalExam instances.
 */
public class FinalExamFactory extends ExamFactory {

    @Override
    public Exam createExam() {
        return new FinalExam();
    }
}
