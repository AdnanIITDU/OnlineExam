/**
 * PART A: Factory Method Pattern
 * Concrete Creator - produces PracticeQuiz instances.
 */
public class PracticeQuizFactory extends ExamFactory {

    @Override
    public Exam createExam() {
        return new PracticeQuiz();
    }
}
