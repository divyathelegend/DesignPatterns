package SingletonPattern;

public class SingletonClass {

    private SingletonClass instance;

    private SingletonClass() {
        // private constructor to prevent instantiation
    }

    public void getInstance() {

        if (instance == null) {
            instance = new SingletonClass();
        } else {
            System.out.println("Instance already created");
        }
    }
}
