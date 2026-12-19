
//Autotöökoda. Töökojas võetakse autod vastu sama korra järgi. Abstraktne klass (abstract class) määrab tööjärjekorra ning iga konkreetne autoklass kirjeldab oma kontrolli. 

// Autotöökoda. Töökojas võetakse autod vastu sama korra järgi. Abstraktne klass (abstract class) määrab tööjärjekorra ning iga konkreetne autoklass kirjeldab oma kontrolli.

public class harjutus13 {
    abstract static class Vehicle {
        private final String name;

        Vehicle(String name) {
            this.name = name;
        }

        abstract String inspect();

        void prepare() {
            System.out.println("Testing " + name + ": " + inspect());
            System.out.println("Inspection sticker applied to " + name + ".");
            System.out.println(name + " is ready to drive.");
        }
    }

    static class RallyCar extends Vehicle {

        public RallyCar() {
            super("Rally car");
        }

        @Override
        String inspect() {
            return "the mud guards are secure";
        }
    }

    static class ElectricCar extends Vehicle {

        public ElectricCar() {
            super("Electric car");
        }

        @Override
        String inspect() {
            return "the battery is charged";
        }
    }

    static class Van extends Vehicle {

        public Van() {
            super("Van");
        }

        @Override
        String inspect() {
            return "the cargo doors lock properly and tire pressure is optimal";
        }
    }

    public static void main(String[] args) {
        Vehicle[] vehicles = { new RallyCar(), new ElectricCar(), new Van() };
        for (Vehicle vehicle : vehicles) {
            vehicle.prepare();
        }
    }
}

// Ülesanne 

// 1. Lisa klass Van ja kirjelda kaubiku kontrolli meetodis inspect. Lisa see massiivi vehicles. 

//  2. Lisa meetodisse prepare pärast kontrolli ühine teade ülevaatuse kleebise kohta. 