import java.util.*;

class MultiCache{

    LinkedHashMap<String,String> L1 =
            new LinkedHashMap<>(10000,0.75f,true);

    HashMap<String,String> L2 = new HashMap<>();

    String get(String video){

        if(L1.containsKey(video))
            return L1.get(video);

        if(L2.containsKey(video)){
            L1.put(video,L2.get(video));
            return L2.get(video);
        }

        return "DatabaseFetch";
    }
}