import java.util.Random;

/**
 * PART D: Question Sourcing Integration
 * Procedurally generates simulated academic question content at runtime.
 * Used by FakerQuestionSource as its content engine.
 */
public class QuestionFaker {

    private static final Random random = new Random();

    private static final String[] MCQ_TEXTS = {
            "Which design pattern is used to create families of related objects?",
            "What is the main purpose of encapsulation in OOP?",
            "Which sorting algorithm has the best average-case complexity?",
            "What does the 'S' in SOLID stand for?"
    };

    private static final String[] TF_TEXTS = {
            "Polymorphism allows objects of different types to be treated as a common supertype.",
            "The Builder pattern is a creational design pattern.",
            "Abstract classes can be instantiated directly in Java.",
            "Static methods can be overridden in Java subclasses."
    };

    private static final String[] ESSAY_TEXTS = {
            "Discuss the advantages and disadvantages of microservices architecture.",
            "Explain how garbage collection works in the JVM.",
            "Compare and contrast the Factory and Abstract Factory design patterns.",
            "Describe the role of design patterns in software engineering."
    };

    private static final String[] PROGRAMMING_TEXTS = {
            "Write a Java program to detect a cycle in a linked list.",
            "Implement a generic stack using an array in Java.",
            "Write a recursive function to compute the nth Fibonacci number.",
            "Implement Dijkstra's shortest path algorithm in Java."
    };

    private static final String[] DIFFICULTIES = {"Easy", "Medium", "Hard"};

    public static MCQQuestion fakeMCQ() {
        String text = MCQ_TEXTS[random.nextInt(MCQ_TEXTS.length)];
        int points = 2 + random.nextInt(3); // 2-4 points
        String difficulty = DIFFICULTIES[random.nextInt(DIFFICULTIES.length)];
        String[] options = {"A", "B", "C", "D"};
        String correct = options[random.nextInt(options.length)];
        return new MCQQuestion(text, points, difficulty, correct);
    }

    public static TrueFalseQuestion fakeTrueFalse() {
        String text = TF_TEXTS[random.nextInt(TF_TEXTS.length)];
        int points = 1;
        String difficulty = DIFFICULTIES[random.nextInt(DIFFICULTIES.length)];
        boolean correct = random.nextBoolean();
        return new TrueFalseQuestion(text, points, difficulty, correct);
    }

    public static EssayQuestion fakeEssay() {
        String text = ESSAY_TEXTS[random.nextInt(ESSAY_TEXTS.length)];
        int points = 10 + random.nextInt(6); // 10-15 points
        String difficulty = "Hard";
        int minWords = 100 + random.nextInt(101); // 100-200 words
        return new EssayQuestion(text, points, difficulty, minWords);
    }

    public static ProgrammingQuestion fakeProgramming() {
        String text = PROGRAMMING_TEXTS[random.nextInt(PROGRAMMING_TEXTS.length)];
        int points = 15 + random.nextInt(11); // 15-25 points
        String difficulty = "Hard";
        return new ProgrammingQuestion(text, points, difficulty, "Java", "return");
    }
}
