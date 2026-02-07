public class User {
    private String username;
    private String password;

    public User(String u, String p) {
        username = u;
        password = p;
    }

    public boolean validate() {
        return username.equals("admin") && password.equals("1234");
    }
}