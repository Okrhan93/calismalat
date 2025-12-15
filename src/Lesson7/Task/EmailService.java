package Lesson7.Task;

public class EmailService implements NotificationService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Email göndərildi: " + message);
    }
}
