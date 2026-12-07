/*
Tsukkel (loop) kordab koodiplokki.
Java-s on kolm põhilist tsükli tüüpi: while, do-while ja for.
For sobib kui sammude arv on teada või kasutatakse loenduri (counter) muutujat.
While kontrollib tingimust enne iga koramist (interation).
Do-while tagab et koodiplokk täidetakse vähemalt ühe korra.
*/


public class Loops {
    public static void main(String[] args) {
        /*
        for-tsüklis täidetakse deklaratsioon int 1 = 1; ainult kord enne kui tsükkel algab.
        */
       for (int i = 0; i <= 10; i++) {
        System.out.println("puppy obstacle cource, lap: " + i); 
           
       }

       /*
       continue jatab vahele sukli praeguse kordamise (iteration) ja läheb järgmise kordamise juurde.
       break katsestab tsukli täielikult.
       */

       for (int basket = 1; basket <=6; basket++) {
        if (basket ==3) {
            continue; // jatab vahele 3. korvi
        }
        if (basket == 5) {
            break; //katkestab tsukli 5.korvi juures
        }
        System.out.println("Checked dog toy basket: " + basket);
       }

       int snacksLeft = 2;
       while (snacksLeft > 0) {
        System.out.println("Puppy snank time! Snacks left: " + snacksLeft);
        snacksLeft--;
       }

       /*
       do-while tagab et koodiplokk täidetakse vähemalt ühe korra.
       */
       int minimumChecks = 0;
       int checkDone = 0;
       do {
        System.out.println("Checking the puppy club card.");
        checkDone++;
       } while (checkDone < minimumChecks);


    //kordamine
    //kirjuta for-tsukkel mis valjastab kursika nelja huppe numbirid uhest neljani.
    //lisa continue mis jatab vahele huppe numbiga kaks


    for (int huppe = 1; huppe <=4; huppe++) {
        if (huppe ==2) {
            continue;
        }
        System.out.println("Checked dog jump: " + huppe);
    }
    
    }
}
