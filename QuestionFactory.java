/**
 * PART B: Abstract Factory Pattern
 * Abstract Factory interface - declares creation methods for each product family member.
 * Each concrete factory will produce a compatible trio of Question, Renderer, and Evaluator.
 */
public interface QuestionFactory {
    Question createQuestion();
    QuestionRenderer createRenderer();
    QuestionEvaluator createEvaluator();
}
