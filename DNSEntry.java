import java.util.*;

class DNSEntry{
    String ip;
    long expiry;

    DNSEntry(String ip,long ttl){
        this.ip = ip;
        this.expiry = System.currentTimeMillis()+ttl;
    }
}

class DNSCache{

    HashMap<String,DNSEntry> cache = new HashMap<>();

    String resolve(String domain){

        DNSEntry entry = cache.get(domain);

        if(entry!=null && entry.expiry>System.currentTimeMillis())
            return entry.ip;

        String newIp = "172.217.14."+new Random().nextInt(255);

        cache.put(domain,new DNSEntry(newIp,300000));

        return newIp;
    }
}