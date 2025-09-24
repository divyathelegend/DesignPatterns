package Memenato.UndoRedo;

public class TextEditorOriginator {

    private String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public MementoClass save(){
        return new MementoClass(text);
    }

    public void restore(MementoClass memento){
        this.text = memento.getText();
        System.out.println("Restored to: " + text);
    }

}
