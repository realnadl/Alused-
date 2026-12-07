/*
Massiv hoiab väärtusi kindlas jaärjekorras.
Iga elemendi juurde pääseb indeksi kaudu.
Indeksid algavad nullist. 
Massiv on kasulik kui tahad töödelda väätuste kogumit ühe tsükli abil.
Java-s massivid tüübi kindlad (type-safe). Näiteks int[] hoiab ainult int-tüüpi väärtusi.
*/

public class Array {
    public static void main(String[] args) {
 
        /*
        int[] on taisrarvude massiiv deklaratsioon int[] snackEarned määrab massivi tüübi ja nime.
        */
        int[] snacksEarned = {4, 7, 10};
        snacksEarned[0] = 5; //omistab esimesele elemdendile uue vaartuse
        System.out.println("Numbers on dogs " + snacksEarned.length );

        for (int index = 0; index < snacksEarned.length; index++) {
            System.out.println("Dog" + (index + 1) + " earned " + snacksEarned[index] + "snacks.");
        }

        //laiendatud for-tsukkel (enhanced for loop) on mugav massiivi elementide läbikäimiseks.
        int total = 0;
        for (int count : snacksEarned) {
            total += count; 
        }
        System.out.println("Total snacks earned: " + total);


        //kordamine
        /*
        loo massiib arvudega 1, 3, 2, 4 kasuta laendatud for-tsuklit et valjastada iga elemendi vaartus ja summa.

        */
int[] massiv = {1, 3, 2, 4}
int sum = 0;
for (int num : massiv)
    System.out.println("element: + num");
sum += num;
}
System.out.println("Sum: " + sum);
int total = 0
for (int count : sncacksEarned) {
    total += count;

}
    
}
