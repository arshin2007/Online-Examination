import java.util.Scanner;

class User {
    String username;
    String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

class Exam {
    String[] questions = {
        "1. Java is a ___ language?\nA) Low level\nB) High level\nC) Machine\nD) Assembly",
        "2. Which keyword is used for inheritance?\nA) this\nB) super\nC) extends\nD) implements",
        "3. Which method is entry point of Java?\nA) start()\nB) main()\nC) run()\nD) init()",
        "4. Which is not a data type?\nA) int\nB) float\nC) real\nD) char",
        "5. JVM stands for?\nA) Java Virtual Machine\nB) Java Variable Method\nC) Just Virtual Machine\nD) None"
    };

    char[] answers = {'B', 'C', 'B', 'C', 'A'};
    int score;

    void startExam() {
        Scanner sc = new Scanner(System.in);

        score = 0; 

        long startTime = System.currentTimeMillis();
        long endTime = startTime + 60000; 

        System.out.println("\n--- Exam Started (60 seconds) ---");

        for (int i = 0; i < questions.length; i++) {

            if (System.currentTimeMillis() > endTime) {
                System.out.println("\nTime's up! Auto submitting...");
                break;
            }

            System.out.println("\n" + questions[i]);
            System.out.print("Enter answer (A/B/C/D): ");
            char ans = sc.next().toUpperCase().charAt(0);

            if (ans == answers[i]) {
                score++;
            }
        }

        System.out.println("\nExam Finished!");
        System.out.println("Your Score: " + score + "/" + questions.length);
    }
}

public class OES {

    static User user = new User("admin", "1234");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== ONLINE EXAM SYSTEM =====");
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void login() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String uname = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        if (uname.equals(user.username) && pass.equals(user.password)) {
            System.out.println("\nLogin Successful!");
            dashboard();
        } else {
            System.out.println("\nInvalid Login!");
        }
    }

    static void dashboard() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== DASHBOARD =====");
            System.out.println("1. Start Exam");
            System.out.println("2. Update Profile & Password");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Exam exam = new Exam(); 
                    exam.startExam();
                    break;

                case 2:
                    updateProfile();
                    break;

                case 3:
                    System.out.println("Logged out successfully!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void updateProfile() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter new username: ");
        user.username = sc.next();

        System.out.print("Enter new password: ");
        user.password = sc.next();

        System.out.println("Profile updated successfully!");
    }
}