
//Parkimisautomaat väljastab parkimispileti kahe mündi eest. 
// Saldo on privaatne väli. Meetodid kontrollivad müntide lisamist ja pileti ostu (encapsulation). 


public class harjutus10 {
    static class ParkingMeter {
    private static final int PRICE = 3;
    private int coins;

    boolean insertCoin(int value) {
        if (value <= 0) {
            return false;
        }
        coins += value;
        return true;
    }

    boolean buyParkingTicket() {
        if (coins < PRICE) {
            return false;
        }
        coins -= PRICE;
        return true;
    }

    int refund() {
        int refundCoins = coins;
        coins = 0;
        return refundCoins;
    }
    
    int getCoins() {
        return coins;
    }

    }

    public static void main(String[] args) {
        ParkingMeter meter = new ParkingMeter();
        meter.insertCoin(1);
        System.out.println("Parking ticket issued?" + meter.buyParkingTicket());
        meter.insertCoin(1);
        meter.insertCoin(1);
        System.out.println("Coins left: " + meter.getCoins());

        meter.insertCoin(2);
        meter.insertCoin(1);
        int refunded = meter.refund();
        System.out.println("Refunded coins: " + refunded); // 3
        System.out.println("Coins left after refund: " + meter.getCoins()); // 0

    }

}


// Ülesanne  

// 1. Muuda pileti hinnaks 3 münti. Lisa pileti ostmiseks piisavalt münte. 

// 2. Lisa meetod refund, mis tagastab allesjäänud müntide arvu ja nullib saldo. 