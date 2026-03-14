import java.util.*;

class User {

    private String userId = "student";
    private String password = "1234";

    public boolean login(String id, String pass) {
        return id.equals(userId) && pass.equals(password);
    }

    public void updateProfile(Scanner sc) {
        System.out.print("Enter new user ID: ");
        userId = sc.next();

        System.out.print("Enter new password: ");
        password = sc.next();

        System.out.println("Profile updated successfully!");
    }
}

class Question {

    String question;
    String[] options;
    int correctAnswer;

    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

class Exam {

    private List<Question> questions = new ArrayList<>();
    private int score = 0;

    public Exam() {

        questions.add(new Question(
                "1. Who invented Java?",
                new String[]{"1. James Gosling", "2. Dennis Ritchie", "3. Bjarne Stroustrup", "4. Guido van Rossum"},
                1));

        questions.add(new Question(
                "2. Which keyword is used for inheritance?",
                new String[]{"1. implement", "2. extends", "3. inherits", "4. using"},
                2));

        questions.add(new Question(
                "3. Java is a?",
                new String[]{"1. Machine Language", "2. Assembly Language", "3. Programming Language", "4. Markup Language"},
                3));
    }

    public void startExam(Scanner sc) {

        long startTime = System.currentTimeMillis();
        long examDuration = 60000; // 60 seconds

        for (Question q : questions) {

            if (System.currentTimeMillis() - startTime > examDuration) {
                System.out.println("\nTime is up! Auto submitting exam...");
                break;
            }

            System.out.println("\n" + q.question);

            for (String option : q.options) {
                System.out.println(option);
            }

            System.out.print("Enter your answer: ");
            int answer = sc.nextInt();

            if (answer == q.correctAnswer) {
                score++;
            }
        }

        System.out.println("\nExam Submitted!");
        System.out.println("Your Score: " + score + "/" + questions.size());
    }
}

public class OnlineExamSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        User user = new User();

        System.out.println("=== Online Examination System ===");

        System.out.print("Enter User ID: ");
        String id = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        if (!user.login(id, pass)) {
            System.out.println("Invalid login!");
            return;
        }

        System.out.println("Login Successful!");

        while (true) {

            System.out.println("\n1. Update Profile");
            System.out.println("2. Start Exam");
            System.out.println("3. Logout");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    user.updateProfile(sc);
                    break;

                case 2:
                    Exam exam = new Exam();
                    exam.startExam(sc);
                    break;

                case 3:
                    System.out.println("Session closed. Logged out.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}