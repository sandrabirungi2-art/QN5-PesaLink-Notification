public class WhatsAppChannel implements NotificationChannel {
    @Override
    public void send(String recipient, String message) {
        System.out.println("  [WHATSAPP]  -> " + recipient + " : " + message);
    }
}
