package task426To428;

import java.util.ArrayList;
import java.util.List;

public class PaymentMain {

    static void main(){
        List<Payment>list = new ArrayList<>();


        Payment p = new CashPayment();
        p.process();

        Payment c = new CardPayment();
        c.process();

        Payment y = new PayPalPayment();
        y.process();


        list.add(p);
        list.add(c);
        list.add(y);

        for(Payment x: list) {
            x.process();
        }

    }
}
