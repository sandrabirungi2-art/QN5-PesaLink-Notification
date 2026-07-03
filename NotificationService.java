import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<NotificationChannel> channels;
    private GatewayConfig config;

    public NotificationService(GatewayConfig config) {
        this.config = config;
        this.channels = new ArrayList<>();
    }

    public void addChannel(NotificationChannel ch) {
        channels.add(ch);
    }

    public void notifyAll(String recipient, String message) {
        for (NotificationChannel channel : channels) {
            channel.send(recipient, message);
        }
    }
}
