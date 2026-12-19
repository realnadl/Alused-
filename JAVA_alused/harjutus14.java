//Proovisõit. Sisesta terminalis linnaauto jaoks 1 või elektriauto jaoks 
// 2. Mõlemad rakendavad liidest (interface) Drivable. Elektriauto saab liidese Signalable kaudu ka märku anda.
// Proovisõit. Sisesta terminalis linnaauto jaoks 1 või elektriauto jaoks
// 2. Mõlemad rakendavad liidest (interface) Drivable. Elektriauto saab liidese Signalable kaudu ka märku anda.
import java.util.Scanner;

public class harjutus14 {

    interface Drivable {
        void drive();
    }

    interface Signalable {
        void signal();
    }

    static class CityCar implements Drivable, Signalable {
        @Override
        public void drive() {
            System.out.println("The city car drives around the block.");
            System.out.println("The city car reverse parks into a tight spot.");
        }

        @Override
        public void signal() {
            System.out.println("The city car uses its turn indicator.");
        }
    }

    static class ElectricCar implements Drivable, Signalable {
        @Override
        public void drive() {
            System.out.println("The electric car pulls away quietly.");
        }

        @Override
        public void signal() {
            System.out.println("The electric car flashes its headlights.");
        }
    }

    static void testDrive(Drivable car) {
        car.drive();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Choose a car: 1 = city car, 2 = electric car.");
        if (!input.hasNextInt()) {
            System.out.println("Please enter 1 or 2.");
            input.close();
            return;
        }
        int choice = input.nextInt();
        input.close();

        if (choice == 1) {
            CityCar cityCar = new CityCar();
            testDrive(cityCar);
            cityCar.signal();
        } else if (choice == 2) {
            ElectricCar electricCar = new ElectricCar();
            testDrive(electricCar);
            electricCar.signal();
        } else {
            System.out.println("Please enter 1 or 2.");
        }
    }
}


//     Ülesanne 

// 1. Lisa meetodisse CityCar.drive esimese tegevuse järel veel üks tegevus, näiteks tagurpidi parkimine. 

// 2. Lase klassil CityCar samuti liidest Signalable rakendada. Lisa märguanne ja kutsu meetod välja, kui valiti linnaauto. 
