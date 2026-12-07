public class harjutus3 {
    enum DriveMode {
        ECO,
        SPORT,
        COMFORT
    }

    public static void main(String[] args) {
    DriveMode mode = DriveMode.COMFORT;
    System.out.println("Drive mode " + mode.name());
    System.out.println("ECO mode? " + (mode == DriveMode.SPORT));    
    }
}

// Ülesanne 
// 1. Lisa režiim COMFORT ja omista see muutujale mode.
//  2. Väljasta kontrolli tulemus: kas mode on võrdne väärtusega DriveMode.SPORT?