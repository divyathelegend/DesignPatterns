package CompositePattern;

import java.util.ArrayList;
import java.util.List;

public class Folder implements CompositeComponent {
    private String name;
    private List<CompositeComponent> components = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }
    public void addFile(CompositeComponent component) {
        components.add(component);
    }

    public void showDetails() {
        System.out.println("Folder Details are : " + name);
        for (CompositeComponent component : components) {
            component.showDetails();
        }
    }

}
