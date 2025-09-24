package Memenato.UndoRedo;


import java.util.Stack;

public class CareTaker {

    Stack<MementoClass> undo = new Stack<>();
    Stack<MementoClass> redo = new Stack<>();

    public void save(TextEditorOriginator editor) {
        undo.add(editor.save());
        redo.clear();
    }

    public void undo(TextEditorOriginator editor) {
        if (!undo.isEmpty()) {
            redo.push(editor.save());
            editor.restore(undo.pop());
        }
    }

    public void redo(TextEditorOriginator editor) {
        if (!redo.isEmpty()) {
            undo.push(editor.save());
            editor.restore(redo.pop());
        }
    }


}
