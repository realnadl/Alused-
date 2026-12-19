


public class harjutus9 {
    static class RallyCar {
    private final String name;
    private int score;
    
    RallyCar(String name) {
        this.name = name;
    }

    void addPoints(int points) {
        score += points;
    }

    void showScore() {
        System.out.println(name + ": " + score + " points");  
        
    }
    }
    static class Checkpoint {
        private final int points;

            public Checkpoint(int points) {
                this.points = points;
            }

        void pass(RallyCar player) {
            player.addPoints(points);
        }
    }


    public static void main(String[] args) {
        RallyCar blueCar = new RallyCar("Blue Coupe");
        RallyCar redCar = new RallyCar("Red Hatchback");
        Checkpoint checkpoint = new Checkpoint(2);
        Checkpoint checkpoint2 = new Checkpoint(3);
    
        checkpoint.pass(blueCar);
        checkpoint2.pass(blueCar);
        checkpoint2.pass(redCar);
        blueCar.showScore();
        redCar.showScore();

    }


}

    
// Ülesanne 

// 1. Loo teine kontrollpunkt, mis annab kolm punkti. Lase sinisel autol see läbida. 

//  2. Lase ka punasel autol esimene kontrollpunkt läbida. Väljasta mõlema auto tulemus. 
