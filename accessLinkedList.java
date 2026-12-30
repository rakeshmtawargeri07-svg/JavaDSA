import java.util.*;

public class accessLinkedList{
    public static void main (String [] args){

    LinkedList x=new LinkedList();
    x.add(8);
    x.add(7);
    x.add(8);
    x.add(89);

    // for (int i=0;i<x.size();i++){
    //     System.out.println(x.get(i));
    // }
    for(Object temp : x){
        System.out.println(temp);
    }
    }
    
}