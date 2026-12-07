public class harjutus5 {
    public static void main(String[] args) {
        String command = "lights";
        
        switch (command) {
            case "park":
                System.out.println("The car parks.");
                break;
            case "horn":
                System.out.println("auto annab helisignaal");
                break;
            case "lights":
            case "headlights":
                System.out.println("the headlights switch on");
                break;
            default:
                System.out.println("unknown car command!");
    
        }
    }
}

// Ülesanne 
// 1. Lisa käsk „horn”, mille peale auto annab helisignaali.
//  2. Rühmita käsud „lights” ja „headlights”, et mõlemad lülitaksid esituled sisse.

