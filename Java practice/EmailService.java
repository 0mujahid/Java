public class EmailService {
    private String smtpServer;
    private int port;
    private String defaultFrom;
    public EmailService(String smtpServer, int port, String defaultFrom){
        this.smtpServer = smtpServer;
        this.port = port;
        this.defaultFrom = defaultFrom;
    }
    public void DisplayInfo(){
        System.out.println("Connect to:" + smtpServer+":" + port);
       
    }
    public void sendSimple(String to, String subject, String body){
        DisplayInfo();
        System.out.println("From: " + defaultFrom + "To:"+to);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
    }
    
}
 class Email{
    private  String from,to,cc,bcc,subject,body;
    private boolean Html,requestReceipt;
    private int timeoutSeconds;
 
    public void sendAdvanced(new Email()){
        DisplayInfo();
        System.out.println("From: " + from + "To:"+to+ "CC:"+cc+"BCC:"+bcc);
        System.out.println("Subject: " + subject+"Timeout:"+timeoutSeconds);
        if(Html){
            System.out.println("Body (HTML): " + body);
       
        }
    }
    public static void main(String[] args){
        EmailService s=new EmailService("smtp.example.com", 25, "noreply@example.com");
        s.sendSimple("alice@example.com","Hi","Hello Alice!");
        Email email=new Email();
        email.sendAdvanced("noreply@example.com","bob@example.com","","","Meeting","At 3pm",false,true,30);
    }
    
}
