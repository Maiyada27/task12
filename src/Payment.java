import java.util.Scanner;

public class Payment {

    private int amount;

    public Payment(int amount){
        setAmount(amount);
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        if(amount>=0) {
            this.amount = amount;
        }else{
            IO.println("Invalid amount");
            this.amount = 0;
    }}



    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Enter amount");
        int newAmount = sc.nextInt();

        Payment p = new Payment(newAmount);


    }
}
