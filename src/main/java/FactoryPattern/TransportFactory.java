package FactoryDesignPattern;

public class TransportFactory {

    public static Transport getTransport(String transportType) {

        if (transportType == null) {
            return null;
        }

        switch (transportType) {
            case "CAR":
                return new Car();
            case "BUS":
                return new Bus();
            case "TRAIN":
                return new Train();
        }
        return null;
    }
}
