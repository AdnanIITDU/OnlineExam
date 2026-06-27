import java.util.ArrayList;
import java.util.List;

/**
 * Central Orchestration Driver
 * Demonstrates the interaction of all three creational design patterns:
 *  - Factory Method  (Exam provisioning)
 *  - Abstract Factory (Question subsystem)
 *  - Builder         (Exam configuration)
 *  - QuestionSource  (Inversion of Control / Dependency Injection)
 */
public class Main {

    public static void main(String[] args) {

        // ─────────────────────────────────────────────────────────────────────
        // STEP 1: Factory Method - select the exam format
        // ─────────────────────────────────────────────────────────────────────
        ExamFactory examFactory = new MidtermExamFactory();
        Exam exam = examFactory.createExam();

        // ─────────────────────────────────────────────────────────────────────
        // STEP 2: Declare the active QuestionSource strategy
        //         Using "Question Bank Mode" - fetches from pre-populated bank
        // ─────────────────────────────────────────────────────────────────────
        String sourcingStrategyLabel = "Question Bank Mode";

        QuestionSource mcqSource         = new BankQuestionSource("MCQ");
        QuestionSource essaySource       = new BankQuestionSource("Essay");
        QuestionSource programmingSource = new BankQuestionSource("Programming");
        QuestionSource tfSource          = new BankQuestionSource("True/False");

        // ─────────────────────────────────────────────────────────────────────
        // STEP 3: Initialise Abstract Factories with the sourcing strategy
        // ─────────────────────────────────────────────────────────────────────
        QuestionFactory mcqFactory1       = new MCQFactory(mcqSource);
        QuestionFactory mcqFactory2       = new MCQFactory(mcqSource);
        QuestionFactory essayFactory      = new EssayFactory(essaySource);
        QuestionFactory programmingFactory= new ProgrammingFactory(programmingSource);
        QuestionFactory trueFalseFactory  = new TrueFalseFactory(tfSource);

        // Generate the question objects
        List<Question> questions = new ArrayList<>();
        questions.add(mcqFactory1.createQuestion());
        questions.add(mcqFactory2.createQuestion());
        questions.add(essayFactory.createQuestion());
        questions.add(programmingFactory.createQuestion());
        questions.add(trueFalseFactory.createQuestion());

        // ─────────────────────────────────────────────────────────────────────
        // STEP 4: Builder Pattern - chain fluent API calls to build config
        // ─────────────────────────────────────────────────────────────────────
        ExamConfiguration config = new ExamBuilder()
                .setTitle("OOP Midterm Exam")
                .setDuration(60)
                .setPassingScore(50)
                .enableNegativeMarking()
                .enableQuestionShuffle()
                .disableCalculator()
                .enableAutoSubmit()
                .build();

        // ─────────────────────────────────────────────────────────────────────
        // STEP 5: Generate and log the unified dashboard summary
        // ─────────────────────────────────────────────────────────────────────
        printDashboard(exam, config, sourcingStrategyLabel, questions);
    }

    /**
     * Prints a structured dashboard summary of the provisioned exam to the console.
     */
    private static void printDashboard(Exam exam,
                                       ExamConfiguration config,
                                       String sourcingStrategyLabel,
                                       List<Question> questions) {

        String separator = "=====================================================================";

        System.out.println(separator);
        System.out.println("EXAM CREATED SUCCESSFULLY");
        System.out.println(separator);

        System.out.println("Type:          " + exam.getType());
        System.out.println("Title:         " + config.getTitle());
        System.out.println("Duration:      " + config.getDuration() + " minutes");
        System.out.println("Passing Score: " + config.getPassingScore() + " Marks");

        System.out.println();
        System.out.println("Configuration Profiles:");
        System.out.println("  " + flag(config.isNegativeMarking())   + " Negative Marking Enabled");
        System.out.println("  " + flag(config.isQuestionShuffle())   + " Question Shuffle Activated");
        System.out.println("  " + flag(config.isCalculatorAllowed()) + " Embedded Calculator Allowed");
        System.out.println("  " + flag(config.isAutoSubmit())        + " Auto-Submit On Timeout");

        System.out.println();
        System.out.println("Question Sourcing Strategy: " + sourcingStrategyLabel);

        System.out.println();
        System.out.println("Compiled Structural Components:");
        for (Question q : questions) {
            System.out.printf("  - [Type: %-12s] Points: %-4d Difficulty: %s%n",
                    q.getType(), q.getPoints(), q.getDifficulty());
        }

        System.out.println(separator);
    }

    /**
     * Returns a checkmark or cross symbol based on a boolean flag.
     */
    private static String flag(boolean enabled) {
        return enabled ? "✓" : "✗";
    }
}
