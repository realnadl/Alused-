
import java.util.Scanner;

public class harjutus7 {
    public static void main(String[] args) {
        String[] parts = {" a spark plug", " a spare mirror", "a headlight bulb", "an engine gears", "a b4olts"};
        Scanner input = new Scanner(System.in);

        System.out.println("Chosse a parts box from 1 to " + parts.length + ":");
        if (!input.hasNextInt()) {
            System.out.println("Please enter a whole number.");
            input.close();
            return;
        }

        int boxNumber = input.nextInt();
        input.close();
        if (boxNumber < 1 || boxNumber > parts.length) {
            System.out.println("That box does not exist.");
            return;
        }

        System.out.println("You found " + parts[boxNumber - 1] + "!");
int closedBoxes = parts.length - 1;
        System.out.println("Boxes left:" + closedBoxes );
    }
}

// Ülesanne

// 1. Lisa neljas kast uue varuosaga. 
//  2. Pärast kasti avamist väljasta suletuks jäänud kastide arv.
