import java.util.*;

class OnlineExamSystem {

    static Scanner sc = new Scanner(System.in);

    // User details
    static String username = "student";
    static String password = "1234";
    static String name = "Student Name";

    static int score = 0;
    static boolean isLoggedIn = false;

    public static void main(String[] args) {

        while (true) {
            login();

            if (isLoggedIn) {
                menu();
            }
        }
    }

    // LOGIN MODULE
    static void login() {
        System.out.println("\n===== ONLINE EXAMINATION SYSTEM =====");
        System.out.print("Username: ");
        String u = sc.nextLine();

        System.out.print("Password: ");
        String p = sc.nextLine();

        if (u.equals(username) && p.equals(password)) {
            isLoggedIn = true;
            System.out.println("\nLogin Successful!\n");
        } else {
            System.out.println("\nInvalid Credentials!\n");
        }
    }

    // MAIN MENU
    static void menu() {
        while (isLoggedIn) {
            System.out.println("1. Update Profile");
            System.out.println("2. Change Password");
            System.out.println("3. Start Exam");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    updateProfile();
                    break;
                case 2:
                    changePassword();
                    break;
                case 3:
                    startExam();
                    break;
                case 4:
                    logout();
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // UPDATE PROFILE
    static void updateProfile() {
        System.out.print("Enter new name: ");
        name = sc.nextLine();
        System.out.println("Profile Updated Successfully!\n");
    }

    // CHANGE PASSWORD
    static void changePassword() {
        System.out.print("Enter old password: ");
        String oldPass = sc.nextLine();

        if (oldPass.equals(password)) {
            System.out.print("Enter new password: ");
            password = sc.nextLine();
            System.out.println("Password Updated Successfully!\n");
        } else {
            System.out.println("Wrong Password!\n");
        }
    }

    // EXAM MODULE WITH TIMER & AUTO SUBMIT
    static void startExam() {

        score = 0;
        long startTime = System.currentTimeMillis();
        long timeLimit = 30 * 1000; // 30 seconds

        String[] questions = {
                "1. Java is a ___ language?",
                "2. Which keyword is used for inheritance?",
                "3. Java program starts from?",
                "4. Java is developed by?",
                "5. Which is not a Java feature?"
        };

        String[][] options = {
                {"a) Low-level", "b) High-level", "c) Assembly", "d) Machine"},
                {"a) extends", "b) implements", "c) inherit", "d) super"},
                {"a) run()", "b) start()", "c) main()", "d) init()"},
                {"a) Microsoft", "b) Google", "c) Sun Microsystems", "d) Apple"},
                {"a) Secure", "b) Portable", "c) Use of pointers", "d) OOP"}
        };

        char[] answers = {'b', 'a', 'c', 'c', 'c'};

        System.out.println("\nExam Started (30 Seconds)\n");

        for (int i = 0; i < questions.length; i++) {

            long currentTime = System.currentTimeMillis();
            if (currentTime - startTime > timeLimit) {
                System.out.println("\n⏰ Time Over! Auto Submitting...\n");
                break;
            }

            System.out.println(questions[i]);
            for (int j = 0; j < 4; j++) {
                System.out.println(options[i][j]);
            }

            System.out.print("Answer: ");
            char userAns = sc.next().charAt(0);

            if (userAns == answers[i]) {
                score++;
            }
            System.out.println();
        }

        showResult();
    }

    // RESULT
    static void showResult() {
        System.out.println("===== RESULT =====");
        System.out.println("Candidate: " + name);
        System.out.println("Score: " + score + "/5");
        System.out.println("Percentage: " + (score * 20) + "%");

        if (score >= 3) {
            System.out.println("Status: PASS ✅");
        } else {
            System.out.println("Status: FAIL ❌");
        }
        System.out.println();
    }

    // LOGOUT & SESSION CLOSE
    static void logout() {
        isLoggedIn = false;
        System.out.println("Session Closed. Logged Out Successfully.\n");
    }
}
