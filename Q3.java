public class Q3 {
    static class Examination {
        void calculateResult() { System.out.println("General Examination"); }
    }

    static class TheoryExamination extends Examination {
        @Override void calculateResult() {
            System.out.println("Theory Result: " + (80 * 0.80 + 70 * 0.20));
        }
    }

    static class PracticalExamination extends Examination {
        @Override void calculateResult() {
            System.out.println("Practical Result: " + (90 * 0.60 + 80 * 0.40));
        }
    }

    static class ProjectExamination extends Examination {
        @Override void calculateResult() {
            System.out.println("Project Result: " + (85 * 0.70 + 90 * 0.30));
        }
    }

    // Demonstrates static method hiding (not overriding).
    static class StaticParent {
        static void display() { System.out.println("Parent static method"); }
        void show() { System.out.println("Parent instance method"); }
    }

    static class StaticChild extends StaticParent {
        static void display() { System.out.println("Child static method"); }
        @Override void show() { System.out.println("Child instance method"); }
    }

    public static void main(String[] args) {
        Examination[] exams = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };
        for (Examination e : exams) e.calculateResult();

        System.out.println("-- Overriding vs method hiding --");
        StaticParent p = new StaticChild();
        p.show();     // Child instance method: runtime overriding
        p.display();  // Parent static method: compile-time selection
    }
}