public class PushChannel implements NotificationChannel {
    @Override
    public void send(String recipient, String message) {
        System.out.println("  [PUSH]      -> " + recipient + " : " + message);
    }
}
