package FactoryPattern;

public class TransportFactory {

    public static Transport getTransport(String transportType) {

        if (transportType == null) {
            return null;
        }

        return switch (transportType) {
            case "CAR" -> new Car();
            case "BUS" -> new Bus();
            case "TRAIN" -> new Train();
            default -> null;
        };
    }
}
