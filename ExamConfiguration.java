/**
 * PART C: Builder Pattern
 * The complex configuration object that is constructed step-by-step.
 * Designed to be immutable once built - all fields set via the Builder only.
 */
public class ExamConfiguration {

    // Core fields
    final String title;
    final int duration;          // in minutes
    final int passingScore;      // mark threshold

    // Behavioral flags
    final boolean negativeMarking;
    final boolean questionShuffle;
    final boolean autoSubmit;
    final boolean calculatorAllowed;

    /**
     * Package-private constructor - only ExamBuilder may instantiate this.
     */
    ExamConfiguration(ExamBuilder builder) {
        this.title             = builder.title;
        this.duration          = builder.duration;
        this.passingScore      = builder.passingScore;
        this.negativeMarking   = builder.negativeMarking;
        this.questionShuffle   = builder.questionShuffle;
        this.autoSubmit        = builder.autoSubmit;
        this.calculatorAllowed = builder.calculatorAllowed;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public String  getTitle()             { return title; }
    public int     getDuration()          { return duration; }
    public int     getPassingScore()      { return passingScore; }
    public boolean isNegativeMarking()    { return negativeMarking; }
    public boolean isQuestionShuffle()    { return questionShuffle; }
    public boolean isAutoSubmit()         { return autoSubmit; }
    public boolean isCalculatorAllowed()  { return calculatorAllowed; }

    @Override
    public String toString() {
        return "ExamConfiguration{" +
               "title='"            + title            + '\'' +
               ", duration="        + duration         + "min" +
               ", passingScore="    + passingScore     +
               ", negativeMarking=" + negativeMarking  +
               ", questionShuffle=" + questionShuffle  +
               ", autoSubmit="      + autoSubmit       +
               ", calculatorAllowed=" + calculatorAllowed +
               '}';
    }
}
