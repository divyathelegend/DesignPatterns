package ProxyPattern;

import java.util.HashMap;
import java.util.Map;

public class ProxyNetworkService implements NetworkService{

    RealNetworkService realNetworkService;
    Map<String,String> cache;

    public ProxyNetworkService(){
        cache = new HashMap<>();
    }

    @Override
    public String fetchData(String input) {
       if(cache.containsKey(input)){
           System.out.println("Fetching data from cache for input: " + input);
           return cache.get(input);
       }
           if(realNetworkService == null){
               realNetworkService = new RealNetworkService();
           }
           String data = realNetworkService.fetchData(input);
           cache.put(input, data);
           return data;
    }
}
