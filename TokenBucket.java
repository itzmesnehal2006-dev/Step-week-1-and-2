import java.util.*;

class TokenBucket{

    int tokens;
    long lastRefill;

    TokenBucket(){
        tokens=1000;
        lastRefill=System.currentTimeMillis();
    }
}

class RateLimiter{

    HashMap<String,TokenBucket> clients = new HashMap<>();

    boolean allow(String id){

        TokenBucket bucket = clients.getOrDefault(id,new TokenBucket());

        if(bucket.tokens>0){
            bucket.tokens--;
            clients.put(id,bucket);
            return true;
        }

        return false;
    }
}