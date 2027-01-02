import java.util.*;

public class accessArrayDeque{
    public static void main(String [] Args){

        ArrayDeque ad=new ArrayDeque();

        ad.add(20);
        ad.add(89);
        ad.add(76);
        ad.add(65);

        //normal for loop cannot access the array deque
        // for(int i=0;i<ad.size();i++){
        //     System.out.println(ad.get(i));
        // }

        for(Object gf : ad){
            System.out.println (gf);
        }

    }
}

