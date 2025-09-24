package AbstractFactoryPattern;

public class WindowsCheckBox implements Checkbox {
    @Override
    public void check() {
        System.out.println("Windows checkbox checked");
    }
}
