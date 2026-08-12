package task429To430;

public class CashPayment {

    void accept(String cashAmount){
        IO.println("Cash amount accepted for: " + cashAmount);
    }

    void accept(Long chequeNumber){
        IO.println("Cheque number accepted for: " + chequeNumber);
    }

    void accept(int payOrder){
        IO.println("Pay order accepted for: " + payOrder);
    }
}
