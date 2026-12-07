public class Enum {
    //enam-tuup sobib etteantud vaartuse jaoks 
    enum PetKind {
        DOG, CAT, BIRD, FISH, RABBIT
    }
    public static void main(String[] args) {
         //PetKind on enam tuup, mis sisaldab etteantud vaartusi
         //see on kasulik kui meil on etteandut vaartused mida ei taha muuta
         PetKind myPet = PetKind.DOG;

         //name() tagastab vaartuse stringiks 
         System.out.println("My pet is a " + myPet.name());


         System.out.print("Is my pet a cat? " + (myPet == PetKind.CAT));
         
         myPet = PetKind.CAT;
         System.out.print("Is my pet a cat? " + (myPet == PetKind.CAT));
    }
}
