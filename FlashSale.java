import java.util.*;

class FlashSale {

    HashMap<String,Integer> stock = new HashMap<>();
    Queue<Integer> waitingList = new LinkedList<>();

    synchronized boolean purchase(String product,int userId){

        int qty = stock.getOrDefault(product,0);

        if(qty>0){
            stock.put(product,qty-1);
            return true;
        }

        waitingList.add(userId);
        return false;
    }

    int checkStock(String product){
        return stock.getOrDefault(product,0);
    }
}