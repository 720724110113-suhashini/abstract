
abstract class Exam {

    final int questionNo = 1;
    final int maxMarks = 10;

    abstract void evaluate(int answer);

    void display() {
        System.out.println("Question Number: " + questionNo);
        System.out.println("Maximum Marks: " + maxMarks);
    }

    public static void main(String[] args) {

        Exam e = new Exam() {

            void evaluate(int answer) {
                if (answer == 2) {
                    System.out.println("Correct Answer");
                    System.out.println("Marks: 10");
                } else {
                    System.out.println("Wrong Answer");
                    System.out.println("Marks: 0");
                }
            }
        };

        e.display();
        e.evaluate(2);
    }
}

