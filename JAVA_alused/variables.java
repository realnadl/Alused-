import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.chrono.MinguoChronology;

import javax.swing.ToolTipManager;

public class variables {
    public static void main( String[] args) {
        //derklareerime muutuja
        int snackCount; //int - taisarvuline muutuja
        //omastamine muutuja vaartuse
        snackCount = 5;
int snackCount2 = 10; // deklareerime ja omastamine vaaruse uhes reas

//snackCount = "15"; //viga 
int puppies = 2; 

System.out.println("Puppies:" + puppies + ", available snacks: " + snackCount);

// byte on 8-bitine täisarvutüüp mis võib võtta väärtusi vahemikus -128 kuni 127

byte puppyAgeMonths = 4; //byte - taisarvuline muutuja mis voitab 1 baiti malu
System.out.println("Puppy age in months: " + puppyAgeMonths);

//short on 16-bitine täisarvutüüp mis võib võtta väärtusi vahemikus -32,768 kuni 32, 767
short footStepsOnWalk = 2_400;
System.out.println("Foot steps on walk:" + footStepsOnWalk);

//long on 64-bitine taisarvutüüp
long puppyVideoViews = 3_000_000_000L; //L Tähestab long tüüpi
System.out.println("Puppy video views: "  + puppyVideoViews);

//float on 32-bitine ujukomaarvutuup
Float roomTemperature = 22.5F; // Float - , f - tahistab float tuupi
System.out.println("Room temprature: " + roomTemperature + "°C");

//double on 64-bitine ujukomaarvutuup
double puppyWeightKg = 3.5; //double - , d - tahistab double tuupi
System.out.println("Puppy weight: " + puppyWeightKg + "kg");

//boolean on toevaartus mis voib olla true voi false
boolean FeedingTime = true; 
//feedingTime = "yes"; // viga,sest boolean voib olla ainult true voi false
System.out.println("Is it feeding time? " + FeedingTime);

//char on 16-bitiline taisarvutuup mis esindab uhte Unicode'i märki 
char room = 'A'; // char - , 'A' - tahistab uhte Unicode'i marki
System.out.println("Feeding room: " + room);

//String on objekt ,is esindab jarjestikuks marke

String keeper = "John"; 
System.out.println("Keeper: " + keeper + ", feeding room " + room);

final int MINUTER_pER_HOUR = 60; // final - muutuja vaartus ei saa muutada
System.out.println("Minutes per hour: " + MINUTER_pER_HOUR);
//MINUTER_pER_HOUR = 61; //viga sest final muutaja vaartus ei saa muutuda


System.out.println("Whole snacks per puppy:" + (snackCount / puppies));
System.out.println("Snacks that left after feeding: " + (snackCount % puppies));
System.out.println("Snacks that left after feeding: " + (double)snackCount / puppies);

//Integer - on wrapper klass mis voimaldab kasutada int tuupi objektina
// valueOf - tagastab Integer objekti ,is esindab antuda int vaartust
Integer backupSnackCount = Integer.valueOf(12);
System.out.print("Backup snak count: " + backupSnackCount);


//long - on wrapper klass mis voimeldab kasutada long tuupi objektina 
Long boxedViews = Long.valueOf(puppyVideoViews);
System.out.print("Puppy videos views (boxed): " + boxedViews);


Double boxedWeight = Double.valueOf(puppyWeightKg);
System.out.println("Puppy weight (boxed): " + boxedWeight + "kg");


//BigInteger - on klass mis võimaldab kasutada suurt vaisarvu 
BigInteger virtualPuppyPoints = new BigInteger("9223372036854775808");
BigInteger updatedVirtualPuppyPoints = virtualPuppyPoints.add(BigInteger.ONE);
System.out.println("Virtual puppy points: " + updatedVirtualPuppyPoints);

BigDecimal biscuitPrice = new BigDecimal("0.10");
BigDecimal ribbonPrice = new BigDecimal("0.20");
BigDecimal totalPrice = biscuitPrice.add (ribbonPrice);
System.out.println("Total price in BigDecimal: " + totalPrice);
System.out.println("Total price in double: " + (0.10 + 0.20));


String puppyName = "DemonTool"; 
int puppyVanusKuud = 15; 
System.out.println("puppy nimi on " + puppyName + ", ja seda puppy vanus on " + puppyVanusKuud);

int treat = 11;
int puppy = 3;
System.out.println(
    }
}
