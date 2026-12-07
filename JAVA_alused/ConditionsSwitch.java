/*  
Switha võimaldab valida uhe vaartuse põhjal sobiva koodiharu.
see kasulik kui on mitu võimalikku väärtust ja igaühe jaoks on erinev tegevus.
*/

public class ConditionsSwitch {

    public static void main(String[] args) {
       String command = "sit";

/*
klassikaline switch sobib näiteks int-, char- ja Stirng-tüüpi väärtuse jaoks.
*/
       switch (command) {
           case "sit":
            System.out.println("Sit, please!");
               break;
            case  "fetch":
             System.out.println("Fetch the ball!");
             break;
           default:
               System.out.println("Unknown command.");
       }
    
    int roomnumber = 2;
    switch (roomnumber) {
        case 1:
        case 2:
            System.out.println("Kitchen room");
            break;
        case 3: 
            System.out.println("Living room");
            break;
        default:
            System.out.println("Unknown room"); }
    
    
    

java 14+
String massage  = switch (command) { 
    case "sit" -> "Sit, please!";
    case "fetch" -> "Fetch the ball!";
    default: -> "Unknown command.";
    };
System.out.println(massage); 

}

/*
Loo String-tuupi muutuja "activity". Kirjuta switch-lause harudega "eat", "play" ja "sleep".
Iga haru valjastab sobiva tegevuse sõnumi. Lisa ka default-haru, mis väljastab "Unknown activity."
*/

public static void main(String[] args) {
    default -> "Unknown command";
};
  System.out.println(massage);

    String activity = "hello";
    switch (activity) {
    case "eat":
        System.out.println("Time to eat");
        break;
    case "play":
        System.out.println("Time to play");
        break;
    case "sleep":
        System.out.println("Time to sleep");
        break;
    default:
        System.out.println("Unknown activity");
}
}