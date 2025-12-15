package Lesson7.Task;

public class Main {
    public static void main(String[] args) {

        User user = new User("Elvin");

        NotificationService emailService = new EmailService();
        NotificationService smsService = new SmsService();

        user.sendNotification(emailService, "Sifarişiniz təsdiqləndi.");
        user.sendNotification(smsService, "Kuryer yoldadır.");
    }
}