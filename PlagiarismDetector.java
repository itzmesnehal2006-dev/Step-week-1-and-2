import java.util.*;

class PlagiarismDetector {

    HashMap<String, Set<String>> ngramMap = new HashMap<>();

    void indexDocument(String docId,String text){

        String[] words = text.split(" ");

        for(int i=0;i<words.length-4;i++){

            String gram = String.join(" ",
                    Arrays.copyOfRange(words,i,i+5));

            ngramMap.putIfAbsent(gram,new HashSet<>());
            ngramMap.get(gram).add(docId);
        }
    }
}