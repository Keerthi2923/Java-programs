abstract class Question {
    String questionText;
    final int maximumMarks;

    Question(String questionText, int maximumMarks) {
        this.questionText = questionText;
        this.maximumMarks = maximumMarks;
    }

    abstract int evaluateAnswer(String answer);

    void display() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maximumMarks);
    }
}

class MCQ extends Question {
    String correctAnswer;

    MCQ(String questionText, int maximumMarks, String correctAnswer) {
        super(questionText, maximumMarks);
        this.correctAnswer = correctAnswer;
    }

    int evaluateAnswer(String answer) {
        if (correctAnswer.equalsIgnoreCase(answer)) {
            return maximumMarks;
        }
        return 0;
    }
}

class DescriptiveQuestion extends Question {
    String expectedKeyword;

    DescriptiveQuestion(String questionText, int maximumMarks, String expectedKeyword) {
        super(questionText, maximumMarks);
        this.expectedKeyword = expectedKeyword;
    }

    int evaluateAnswer(String answer) {
        if (answer.toLowerCase().contains(expectedKeyword.toLowerCase())) {
            return maximumMarks;
        }
        return 0;
    }
}

public class OnlineExaminationPlatform {
    public static void main(String[] args) {
        Question q1 = new MCQ("Which language is used for Java programming?", 5, "Java");
        Question q2 = new DescriptiveQuestion("Explain OOP", 10, "object");

        q1.display();
        System.out.println("Marks Obtained: " + q1.evaluateAnswer("Java"));

        System.out.println();

        q2.display();
        System.out.println("Marks Obtained: " +
                q2.evaluateAnswer("OOP is based on object and classes"));
    }
}