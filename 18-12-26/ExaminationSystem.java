
class Examination {

    double calculateResult() {
        return 0;
    }

    static void display() {
        System.out.println("General Examination");
    }
}

class TheoryExamination extends Examination {

    @Override
    double calculateResult() {
        return 80 * 0.80 + 70 * 0.20;
    }

    static void display() {
        System.out.println("Theory Examination");
    }
}

class PracticalExamination extends Examination {

    @Override
    double calculateResult() {
        return 90 * 0.60 + 80 * 0.40;
    }
}

class ProjectExamination extends Examination {

    @Override
    double calculateResult() {
        return 85 * 0.70 + 90 * 0.30;
    }
}

public class ExaminationSystem {
    public static void main(String[] args) {

        Examination[] exams = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };

        for (Examination e : exams) {
            System.out.println("Result: " + e.calculateResult());
        }

        Examination e = new TheoryExamination();

        e.display();

        System.out.println("Runtime Result: "
                + e.calculateResult());
    }
}
