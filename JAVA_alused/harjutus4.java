public class harjutus4 {
    public static void main(String[] args) {
        int carsAdmitted = 0;
        boolean hasPass = true;
        String accesCode = "42";

        if (hasPass) {
            if ("4242".equals(accesCode)) {
                carsAdmitted = 1;
                System.out.println("The garage gate opens!" );
            } else if ("42".equals(accesCode)) {
                System.out.println("Tuleb sisestada veel kaks numbrid");
            } else {
                System.out.println("Incorrect garage code.");
            }
        } else {
            System.out.println("The driver needs a pass.");
        }
        System.out.println("carsAdmitted number: " + carsAdmitted);
    }
}

// Ülesanne
// 1. Deklareeri int carsAdmitted = 0. Kui tõkkepuu avaneb, omista muutujale väärtus 1. Väljasta see pärast tingimuslauset.
//   2. Lisa koodi „42” jaoks else if-haru. Näita teadet, et tuleb sisestada veel kaks numbrit.

