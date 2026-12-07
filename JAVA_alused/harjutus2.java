public class harjutus2 {
    public static void main(String[] args) {
        String carModel = "Blue Hatchback";
        boolean pitStop = true;
        int gates = 3;
        int cleanFinishBonus = 3;
        final int POINTS_PER_GATE = 2;

        int score = (gates + cleanFinishBonus) * POINTS_PER_GATE;
        System.out.println(carModel + " passed " + gates + " gates.");
        System.out.println("Slalom score: " + score);
        System.out.println(pitStop);

    //Ülesanne
//1. Lisa int-tüüpi muutuja cleanFinishBonus väärtusega 3 ja liida see punktisummale.
//2. Lisa boolean-tüüpi muutuja pitStop väärtusega true ja väljasta see pärast punktisummat.

    }
}
