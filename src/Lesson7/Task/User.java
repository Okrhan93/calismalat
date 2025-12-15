package Lesson7.Task;
public class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public void sendNotification(NotificationService service, String message) {
        System.out.println(name + " üçün bildiriş göndərilir...");
        service.sendMessage(message);
    }
}


