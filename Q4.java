public class Q4 {
    static class Notification {
        protected void sendNotification(String message) {
            System.out.println("General Notification: " + message);
        }
    }

    static class EmailNotification extends Notification {
        @Override public void sendNotification(String message) {
            System.out.println("Email Notification: " + message);
        }
    }

    static class SMSNotification extends Notification {
        @Override public void sendNotification(String message) {
            System.out.println("SMS Notification: " + message);
        }
    }

    static class PushNotification extends Notification {
        @Override public void sendNotification(String message) {
            System.out.println("Push Notification: " + message);
        }
    }

    static void send(Notification n, String message) {
        n.sendNotification(message);
    }

    public static void main(String[] args) {
        send(new EmailNotification(), "Welcome!");
        send(new SMSNotification(), "Your OTP is 1234");
        send(new PushNotification(), "New message received");
    }
}