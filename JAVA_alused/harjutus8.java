
/*
Autode ringiloendurid. Kaks autot on kaks objekti (objects). Kummalgi on oma ringiloendur. 
Meetod completeLap lisab ringi ainult sellele autole, millel meetod välja kutsuti.
*/

public class harjutus8 {
    static class Car {
        String name;
        int laps;

        Car(String name) {
            this.name = name;
        }

        void completeLap() {
            laps++;
        }
        
        void showLaps() {
            System.out.println(name + ": " + laps);
        }
    }

    public static void main(String[] args) {
        Car blueCar = new Car("Blie Coupe");
        Car redCar = new Car("Red Hatchvack");
        Car whiteCar = new Car ("White Wolf");
        blueCar.completeLap();
        blueCar.completeLap();
        redCar.completeLap();
        redCar.completeLap();
        blueCar.showLaps();
        redCar.showLaps();
        whiteCar.showLaps();
    }
}

/*
Ülesanne 

1. Lase punasel autol sõita veel üks ring. Kontrolli mõlema auto ringiloendurit. 

 2. Loo kolmas auto ja väljasta selle ringiloenduri algväärtus. 
*/