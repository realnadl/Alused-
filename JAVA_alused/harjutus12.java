// Boksiala. Boksialale saabuvad eri autod.
// Tänu polümorfismile (polymorphism) annab sama serviceAction-väljakutse tsüklis eri tulemusi.

public class harjutus12 {
    static class Car {
        public String serviceAction() {
            return "gets a quick inspection";
        }
    }

    static class RallyCar extends Car {
        @Override
        public String serviceAction() {
            return "gets mud washed off its windshield";
        }
    }

    static class RaceCar extends Car {
        @Override
        public String serviceAction() {
            return "gets fresh tires";
        }
    }

    static class ElectricCar extends Car {
        @Override
        public String serviceAction() {
            return "gets a battery check and fast charge";
        }
    }

    public static void main(String[] args) {
        Car[] cars = {new RallyCar(), new RaceCar(), new ElectricCar()};
        int count = 1;

        for (Car car : cars) {
            System.out.println("Car #" + count + ": This car " + car.serviceAction() + "!");
            count++;
        }
    }
}

// Ülesanne 

// 1. Lisa alamklass ElectricCar. Kirjuta serviceAction üle ja lisa elektriauto massiivi cars. 

//  2. Lisa tsüklisse loendur ja väljasta auto number enne hoolduse kirjeldust. 