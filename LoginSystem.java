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
            studentList.append(new Student(username, name));
            System.out.println("Account created for '" + username + "'.");
        } else {
            System.out.println("Welcome back, '" + username + "'.");
        }
        Student student = studentList.search(username);
        if (student != null) student.setLoggedIn(true);
        sessionStack.pushEvent(username, "LOGIN");
    }

    public void studentLogout(String username) {
        Student student = studentList.search(username);
        if (student != null) student.setLoggedIn(false);
        sessionStack.pushEvent(username, "LOGOUT");
    }

    public boolean adminLogin(String username, String password) {
        return username.equals("adminNesith") && password.equals("superadmin2002");
    }

    public void printAllStudents() { studentList.traverse(); }
    public void printSessionHistory() { sessionStack.printHistory(); }
    public boolean isRegisteredStudent(String username) { return studentList.search(username) != null; }
    public String getStudentName(String username) {
        Student student = studentList.search(username);
        return student != null ? student.getName() : username;
    }
}
