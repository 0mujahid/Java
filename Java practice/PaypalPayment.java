abstract class Payment {
    double amount;
    public Payment(double amount){
        this.amount = amount;
    }
    public abstract void processPayment();
}
 class CreditCardPayment extends Payment{
  String cardNumber;
  public CreditCardPayment(double amount, String cardNumber){
        super(amount);
        this.cardNumber = cardNumber;
  }
    @Override
    public void processPayment(){
        System.out.println("Processing credit card payment of $" + amount + " using card number " + cardNumber);
    }
}
public class PaypalPayment extends Payment{
    String email;
    public PaypalPayment(double amount, String email){
        super(amount);
        this.email = email;
    }
    @Override
    public void processPayment(){
        System.out.println("Processing PayPal payment of $" + amount + " using email " + email);
    }
    public static void main(String [] args){
        CreditCardPayment ccp = new CreditCardPayment(1000,"102231" );
        ccp.processPayment();
        PaypalPayment ppp= new PaypalPayment(400,"mujahid@gmail.com" );
        ppp.processPayment();
    }
}
