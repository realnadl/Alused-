public class harjutus6 {
    public static void main(String[] args) {
        int bonusPoints = 0;
        int totalLaps = 6;
        for (int lap = 1; lap <=totalLaps; lap++) {
            System.out.println("the race car finishes lap " + lap);
            if (lap % 2 == 0) {
                bonusPoints++;
                System.out.println("One bonus point!");
            }
        }
        System.out.println("Bonus points: " + bonusPoints);
        
        if (bonusPoints >= 2) {
            System.out.println("Gold medal!");
        }

    }
}

// Ülesanne
// 1. Lisa int totalLaps = 6 ja kasuta muutujat tsükli ülempiirina.
//  2. Kasuta if-lauset, et kahe või enama punkti korral väljastada punktisumma järel „Gold medal!”
