import java.util.Scanner;

public class CarDrive {

    static void main(){
        Scanner sc = new Scanner(System.in);

        Car car = new Car();
        car.plate = "5324A";
        car.color = "Silver";

        car.drive();
        car.brake();

        IO.println("Enter car colour:");
        String newColor = sc.nextLine();
        IO.println("Enter plate:");
        String newPlate = sc.nextLine();

        Car car1 = new Car();
        car1.color= newColor;
        car1.plate= newPlate;

        car1.drive();

    }
}
