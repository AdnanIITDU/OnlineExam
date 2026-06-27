/**
 * PART B & D: Abstract Factory + Question Sourcing
 * Concrete Factory - produces the True/False product family.
 * Accepts a QuestionSource via dependency injection (Inversion of Control).
 */
public class TrueFalseFactory implements QuestionFactory {

    private final QuestionSource source;

    public TrueFalseFactory(QuestionSource source) {
        this.source = source;
    }

    @Override
    public Question createQuestion() {
        return source.getQuestion();
    }

    @Override
    public QuestionRenderer createRenderer() {
        return new TrueFalseRenderer();
    }

    @Override
    public QuestionEvaluator createEvaluator() {
        return new TrueFalseEvaluator();
    }
}
