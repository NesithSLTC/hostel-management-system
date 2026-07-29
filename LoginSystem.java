public class LoginSystem {

    private UsernameSet usernameSet;
    private StudentLinkedList studentList;
    private SessionStack sessionStack;

    public LoginSystem() {
        usernameSet = new UsernameSet();
        studentList = new StudentLinkedList();
        sessionStack = new SessionStack();
    }


    public void studentLogin(String username, String name) {
        if (!usernameSet.contains(username)) {
            usernameSet.add(username);
            Student newStudent = new Student(username, name);
            studentList.append(newStudent);
            System.out.println("Account created for '" + username + "'.");
        } else {
            System.out.println("Welcome back, '" + username + "'.");
        }

        Student student = studentList.search(username);
        if (student != null) {
            student.setLoggedIn(true);
        }
        sessionStack.pushEvent(username, "LOGIN");
        System.out.println("'" + username + "' logged in.");
    }


    public void studentLogout(String username) {
        Student student = studentList.search(username);
        if (student == null) {
            System.out.println("No such student: '" + username + "'.");
            return;
        }
        student.setLoggedIn(false);
        sessionStack.pushEvent(username, "LOGOUT");
        System.out.println("'" + username + "' logged out.");
    }


    public boolean adminLogin(String username, String password) {
        if (AdminAuth.validate(username, password)) {
            System.out.println("Admin login successful. Welcome, " + username + ".");
            return true;
        } else {
            System.out.println("Admin login failed: incorrect username or password.");
            return false;
        }
    }

    public void printAllStudents() {
        System.out.println("\n--- Registered students ---");
        studentList.traverse();
    }

    public void printSessionHistory() {
        System.out.println("\n--- Session history (most recent first) ---");
        sessionStack.printHistory();
    }


    public boolean isRegisteredStudent(String username) {
        return studentList.search(username) != null;
    }


    public String getStudentName(String username) {
        Student student = studentList.search(username);
        return student != null ? student.getName() : username;
    }
}
