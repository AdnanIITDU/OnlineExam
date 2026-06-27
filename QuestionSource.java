/**
 * PART D: Question Sourcing Integration
 * Inversion of Control interface - decouples the origin of question data.
 * Concrete factories accept this via dependency injection.
 */
public interface QuestionSource {
    Question getQuestion();
}
