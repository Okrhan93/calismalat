package Lesson7.app;


public class Main {
    public static void main(String[] args) {

        User u1 = new User("ali", "User");
        u1.printInfo();

        System.out.println("----------------");

        Admin a1 = new Admin("mehmet");
        a1.printInfo();
        a1.showAdminPanel();
    }
}