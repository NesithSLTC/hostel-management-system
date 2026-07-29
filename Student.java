
public class Student {
    private String username;
    private String name;
    private boolean loggedIn;

    public Student(String username, String name) {
        this.username = username;
        this.name = name;
        this.loggedIn = false;
    }

    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }

    @Override
    public String toString() {
        return "Student{username='" + username + "', name='" + name +
               "', loggedIn=" + loggedIn + "}";
    }
}
