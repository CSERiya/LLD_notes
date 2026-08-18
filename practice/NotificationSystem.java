package practice;

import java.util.*;

interface Notification {
    public void send(String message);
}

class EmailNotification implements Notification {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SMSNotification implements Notification {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

class PushNotification implements Notification {
    public void send(String message) {
        System.out.println("Push: " + message);
    }
}

public class NotificationSystem {
    public static void main(String[] args) {
        // EmailNotification email = new EmailNotification();
        // SMSNotification sms = new SMSNotification();
        // PushNotification push = new PushNotification();

        // email.send("Hello");
        // sms.send("Hello");
        // push.send("Hello");

        List<Notification> notifications = new ArrayList<>();

        notifications.add(new EmailNotification());
        notifications.add(new SMSNotification());
        notifications.add(new PushNotification());

        for (Notification n : notifications) {
            n.send("Hello");
        }

    }
}
