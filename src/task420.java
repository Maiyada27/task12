import java.util.Scanner;

public class task420 {

    static void main(){
        Scanner sc = new Scanner(System.in);
        IO.println("Enter answer: ");
        String answer = sc.nextLine();

        if(answer == "yes") {
            IO.println("used ==");
        }

        if(answer.equals("yes")) {
            IO.println("used .equals");
        }    /*got this as an output and did not get anything from using ==*/

    }
}
