public class Login {

    private static final String REGISTERED_USERNAME = "RickyBez";
    private static final String REGISTERED_PASSWORD = "@Asapricky6";

    public static boolean loginUser(String username, String password) {
        if (username.equals(REGISTERED_USERNAME) && password.equals(REGISTERED_PASSWORD)) {
            System.out.println("Login successful! Welcome " + username + ".");
            return true;
        } else {
            System.out.println("Username or password incorrect, exiting.");
            return false;
        }
    }
}