package task426To428;

public class PaymentMain {

    static void main(){
        Payment p = new CashPayment();
        p.process();

        Payment c = new CardPayment();
        c.process();

        Payment y = new PayPalPayment();
        y.process();



    }
}
