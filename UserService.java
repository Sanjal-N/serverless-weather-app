public class UserService {
    
    public void processUserData(String username) {
        // BUG 1: Will throw NullPointerException if username is null
        if (username.equals("admin")) {
            System.out.println("Admin logged in");
        }

        // BUG 2: Hardcoded security credentials
        String databasePassword = "superSecretPassword123!";

        // BUG 3: Divide by zero and empty catch block
        try {
            int mathError = 100 / 0;
        } catch (Exception e) {
            // BUG 4: Swallowing the exception (doing nothing when it fails)
        }
    }
}
