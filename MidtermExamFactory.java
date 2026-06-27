/**
 * PART A: Factory Method Pattern
 * Concrete Creator - produces MidtermExam instances.
 */
public class MidtermExamFactory extends ExamFactory {

    @Override
    public Exam createExam() {
        return new MidtermExam();
    }
}
