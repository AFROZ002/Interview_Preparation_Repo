package Day6;

interface  NotificationService{
    void sendNotification(String message);

}
class  EmailNotification implements  NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification sent with message: " + message);
    }

}
class  SMSNotification implements  NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification sent with message: " + message);
    }

}
class PushNotification implements  NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification sent with message: " + message);
    }

}

public class PolymorphismDemo {
    public static void main(String[] args) {
        NotificationService notification;

        notification=new EmailNotification();

        notification.sendNotification("Welcome User");

        notification =new SMSNotification();
        notification.sendNotification("Your OTP is 123456");

        notification=new PushNotification();
        notification.sendNotification("You have a new message");



    }
}
