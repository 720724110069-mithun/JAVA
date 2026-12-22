abstract class Question {
    protected String questionText;
    private final int maximumMarks;

    Question(String questionText, int maximumMarks) {
        this.questionText = questionText;
        this.maximumMarks = maximumMarks;
    }

    abstract int evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maximumMarks);
    }
}

class MultipleChoiceQuestion extends Question {
    private String correctAnswer;

    MultipleChoiceQuestion(String text, int marks, String correctAnswer) {
        super(text, marks);
        this.correctAnswer = correctAnswer;
    }

    int evaluateAnswer(String answer) {
        return correctAnswer.equalsIgnoreCase(answer) ? 1 : 0;
    }
}

class DescriptiveQuestion extends Question {
    private String expectedKeyword;

    DescriptiveQuestion(String text, int marks, String expectedKeyword) {
        super(text, marks);
        this.expectedKeyword = expectedKeyword;
    }

    int evaluateAnswer(String answer) {
        return answer.toLowerCase().contains(expectedKeyword.toLowerCase()) ? 1 : 0;
    }
}

public class OnlineExaminationPlatform {
    public static void main(String[] args) {
        Question q1 = new MultipleChoiceQuestion("Which language is used here?", 1, "Java");
        Question q2 = new DescriptiveQuestion("Explain object oriented programming", 5, "object");

        q1.displayQuestion();
        System.out.println("Evaluation Result: " + q1.evaluateAnswer("Java"));

        System.out.println();

        q2.displayQuestion();
        System.out.println("Evaluation Result: " + q2.evaluateAnswer("Object oriented programming uses classes and objects"));
    }
}
