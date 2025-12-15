package Lesson7.app;


public class Admin extends User {

    public Admin(String username) {
        super(username, "Admin");    // Parent konstruktoruna dəyər ötürürük
    }

    public void showAdminPanel() {
        // username protected olduğu üçün burda görünə bilir
        System.out.println("Admin panel opened for: " + username);
    }
}