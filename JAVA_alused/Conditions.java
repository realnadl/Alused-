public class Conditions {

    public static void main(String[] args) {
        int age = 11;
        boolean hasTicket = true;
        boolean withAdult = true; 

        if (!hasTicket) { 
            System.out.println("Pick up a ticket at the entrance.");
        } else if (age >= 12) {
            System.out.println("You can enter the show.");
        } else {
            if (withAdult) {
                System.out.println("You can inter with adult");
            } else {
                System.out.println("You need need to be accompanied by an adult");
            }
            
        }
    String animal = "cat";
    boolean hasAccess = hasTicket && (age >=12 || withAdult);
    if (hasAccess && "cat".equals(animal)) {
        System.out.println("show start in 5 minutes");
    }

    }
}


