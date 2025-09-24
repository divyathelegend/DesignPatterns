package ProxyPattern;

public class RealNetworkService implements NetworkService{

    private String data;

    @Override
    public String fetchData(String input) {
        data = "Fetching data from the network with input: " + input;
        return data;
    }
}
