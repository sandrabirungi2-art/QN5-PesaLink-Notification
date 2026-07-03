public class GatewayConfig {
    private static GatewayConfig instance;
    private String smsGateway;
    private String emailHost;
    private String whatsappApi;
    private int retryCount;

    private GatewayConfig() {
        this.smsGateway = "sms.africastalking.com";
        this.emailHost = "smtp.africastalking.com";
        this.whatsappApi = "api.whatsapp.com/v2/africastalking";
        this.retryCount = 5;
    }

    public static synchronized GatewayConfig getInstance() {
        if (instance == null) {
            instance = new GatewayConfig();
        }
        return instance;
    }

    public String getSmsGateway() {
        return smsGateway;
    }

    public String getEmailHost() {
        return emailHost;
    }

    public String getWhatsappApi() {
        return whatsappApi;
    }

    public int getRetryCount() {
        return retryCount;
    }
}
