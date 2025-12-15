package Lesson7.app;

public class User {
    protected String username;   // Field
    protected String role;

    // Konstruktor
    public User(String username, String role) {
        this.username = username;  // Konstruktor parametrlərini field-ə yazırıq
        this.role = role;
    }

    public void printInfo() {
        System.out.println("Username: " + username);
        System.out.println("Role: " + role);
    }
}
