/**
 * PART B & D: Abstract Factory + Question Sourcing
 * Concrete Factory - produces the Programming product family.
 * Accepts a QuestionSource via dependency injection (Inversion of Control).
 */
public class ProgrammingFactory implements QuestionFactory {

    private final QuestionSource source;

    public ProgrammingFactory(QuestionSource source) {
        this.source = source;
    }

    @Override
    public Question createQuestion() {
        return source.getQuestion();
    }

    @Override
    public QuestionRenderer createRenderer() {
        return new ProgrammingRenderer();
    }

    @Override
    public QuestionEvaluator createEvaluator() {
        return new ProgrammingEvaluator();
    }
}
