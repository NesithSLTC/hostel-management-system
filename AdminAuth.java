public class AdminAuth {

    private static final String ADMIN_USERNAME = "adminNesith";
    private static final String ADMIN_PASSWORD = "superadmin2002";


    public static boolean validate(String username, String password) {
        return ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password);
    }
}
