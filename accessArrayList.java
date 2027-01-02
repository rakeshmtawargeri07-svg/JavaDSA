import java.util.ArrayList;
public class accessArrayList{
    public static void main(String [] Args){
        ArrayList x=new ArrayList(); 
        x.add(50);
        x.add(60);
        x.add(70);
        x.add(80);
        System.out.println(x);
        //this output is the printing of array not assesing

        for(int i=0;i<x.size();i++){
            System.out.println(x.get(i));
            //this output is the accessing of arraylist
        }
    }
}