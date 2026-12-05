public class Login {

    private final String username = "admin";
    private final String password = "1234";

    public boolean authenticate(String user, String pass) {
        return username.equals(user) && password.equals(pass);
    }

    public void displayLoginMessage() {
        System.out.println("\n================================");
        System.out.println("         HOSTEL HUB LOGIN");
        System.out.println("================================");
    }
}
