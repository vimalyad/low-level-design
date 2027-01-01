import package1.Concert;
import package2.Car;

public class Main {
    public static void main(String[] args) {

        ///  Abstraction:- Hiding unnecessary details and showing only valuable information (abstract classes and interfaces)


        Concert concert = new Concert("Harmony", 1000, "Bangalore");
        /// concert.displayDetails();


        Car car = new Car();
        car.start();
        car.accelerate();
        car.stop();
        car.upgradeEngine();
        car.start();
        car.startMusic();
        car.stop();
    }
}
