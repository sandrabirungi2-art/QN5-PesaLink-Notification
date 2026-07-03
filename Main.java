public class Main {
    public static void main(String[] args) {
        GatewayConfig config = GatewayConfig.getInstance();

        System.out.println("+================================================+");
        System.out.println("|   SANDRA - NOTIFICATION GATEWAY DEMO           |");
        System.out.println("+================================================+");

        System.out.println("\n  >> Gateway Configuration (Singleton)");
        System.out.println("  -------------------------------------------");
        System.out.println("  SMS Provider  : " + config.getSmsGateway());
        System.out.println("  Email Server  : " + config.getEmailHost());
        System.out.println("  WhatsApp API  : " + config.getWhatsappApi());
        System.out.println("  Retry Attempts: " + config.getRetryCount());

        // Send on all channels
        System.out.println("\n  >> Dispatching Notifications (All Channels)");
        System.out.println("  -------------------------------------------");
        NotificationService service1 = new NotificationService(config);
        service1.addChannel(new SmsChannel());
        service1.addChannel(new EmailChannel());
        service1.addChannel(new PushChannel());
        service1.addChannel(new WhatsAppChannel());
        service1.notifyAll("0789876543", "Your payment of UGX 250,000 to Jane was confirmed");

        // SMS only
        System.out.println("\n  >> Dispatching Notification (SMS Only)");
        System.out.println("  -------------------------------------------");
        NotificationService service2 = new NotificationService(config);
        service2.addChannel(new SmsChannel());
        service2.notifyAll("0701112233", "Your account has been credited with UGX 50,000");

        // Singleton check
        GatewayConfig config2 = GatewayConfig.getInstance();
        System.out.println("\n  >> Singleton Verification");
        System.out.println("  -------------------------------------------");
        System.out.println("  Instance A hash : " + System.identityHashCode(config));
        System.out.println("  Instance B hash : " + System.identityHashCode(config2));
        System.out.println("  Are same object?: " + (config == config2));

        System.out.println("\n+================================================+");
        System.out.println("|            Demo Complete                        |");
        System.out.println("+================================================+");
    }
}
