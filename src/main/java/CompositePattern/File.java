package CompositePattern;

public class File implements CompositeComponent{

    private String name;

    public File(String name) {
        this.name = name;
    }

    public void showDetails() {
        System.out.println("File Details are : " + name);
    }

}
