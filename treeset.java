import java.util.*;

public class treeset{
    public static void main (String [] args){

        TreeSet TS = new TreeSet();
        TS.add(10);
        TS.add(20);
        TS.add(15);
        TS.add(30); 
        System.out.println("Tree Set: " + TS);
        //output here is in sorted manner even if we written in random manner


        //methods
//here the value given in the parameter is not present in the treeset so it will return the next higher value present in the treeset
        System.out.println("Ceiling of 11: " + TS.ceiling(11));
        System.out.println("Floor of 25: " + TS.floor(16));
        System.out.println("Higher of 20: " + TS.higher(11));
        System.out.println("Lower of 15: " + TS.lower(16));

        //here the value given in the parameter is present in the treeset so it will return the same value present in the treeset
        System.out.println("Ceiling of 20: " + TS.ceiling(20)); 
        System.out.println("Floor of 15: " + TS.floor(15));
        System.out.println("Higher of 15: " + TS.higher(15));   
        System.out.println("Lower of 20: " + TS.lower(20));

    }
}