/**
 * PART C: Builder Pattern
 * Fluent Builder - constructs ExamConfiguration step-by-step.
 * Prevents constructor bloat and produces a readable, safe build pipeline.
 *
 * Usage example:
 *   ExamConfiguration config = new ExamBuilder()
 *       .setTitle("OOP Midterm Exam")
 *       .setDuration(60)
 *       .setPassingScore(50)
 *       .enableNegativeMarking()
 *       .enableQuestionShuffle()
 *       .enableAutoSubmit()
 *       .build();
 */
public class ExamBuilder {

    // Fields mirroring ExamConfiguration (package-access for copy constructor)
    String  title             = "Untitled Exam";
    int     duration          = 60;
    int     passingScore      = 40;
    boolean negativeMarking   = false;
    boolean questionShuffle   = false;
    boolean autoSubmit        = false;
    boolean calculatorAllowed = false;

    // ── Setter methods (fluent API) ───────────────────────────────────────────

    public ExamBuilder setTitle(String title) {
        this.title = title;
        return this;
    }

    public ExamBuilder setDuration(int minutes) {
        if (minutes <= 0) throw new IllegalArgumentException("Duration must be positive.");
        this.duration = minutes;
        return this;
    }

    public ExamBuilder setPassingScore(int score) {
        if (score < 0) throw new IllegalArgumentException("Passing score cannot be negative.");
        this.passingScore = score;
        return this;
    }

    public ExamBuilder enableNegativeMarking() {
        this.negativeMarking = true;
        return this;
    }

    public ExamBuilder disableNegativeMarking() {
        this.negativeMarking = false;
        return this;
    }

    public ExamBuilder enableQuestionShuffle() {
        this.questionShuffle = true;
        return this;
    }

    public ExamBuilder disableQuestionShuffle() {
        this.questionShuffle = false;
        return this;
    }

    public ExamBuilder enableAutoSubmit() {
        this.autoSubmit = true;
        return this;
    }

    public ExamBuilder disableAutoSubmit() {
        this.autoSubmit = false;
        return this;
    }

    public ExamBuilder enableCalculator() {
        this.calculatorAllowed = true;
        return this;
    }

    public ExamBuilder disableCalculator() {
        this.calculatorAllowed = false;
        return this;
    }

    // ── Terminal method ───────────────────────────────────────────────────────

    /**
     * Validates and constructs the final immutable ExamConfiguration.
     *
     * @return a fully initialised ExamConfiguration object.
     */
    public ExamConfiguration build() {
        if (title == null || title.isBlank()) {
            throw new IllegalStateException("Exam title must not be empty.");
        }
        return new ExamConfiguration(this);
    }
}
