
package DesignPattern;

import java.util.Stack;

/*
 * Pattern 18: Memento Pattern
 * Save and restore the previous state of a text editor.
 */

public class MementoPatternDemo {

    // Originator class
    static class Editor {

        private String content;

        public void setContent(String content) {
            this.content = content;
        }

        public String getContent() {
            return content;
        }

        // Save current state
        public Memento saveState() {
            return new Memento(content);
        }

        // Restore previous state
        public void restoreState(Memento memento) {
            content = memento.getSavedContent();
        }
    }

    // Memento class stores editor state
    static class Memento {

        private final String savedContent;

        public Memento(String content) {
            this.savedContent = content;
        }

        private String getSavedContent() {
            return savedContent;
        }
    }

    // Caretaker class manages saved states
    static class Caretaker {

        private Stack<Memento> history = new Stack<>();

        public void save(Memento memento) {
            history.push(memento);
        }

        public Memento undo() {

            if (!history.isEmpty()) {
                return history.pop();
            }

            return null;
        }
    }

    // Main method
    public static void main(String[] args) {

        Editor editor = new Editor();
        Caretaker caretaker = new Caretaker();

        // Write first content
        editor.setContent("Hello");
        caretaker.save(editor.saveState());

        System.out.println("Current Content: " + editor.getContent());

        // Update content
        editor.setContent("Hello Java");
        caretaker.save(editor.saveState());

        System.out.println("Current Content: " + editor.getContent());

        // Update content again
        editor.setContent("Hello Java Programming");

        System.out.println("Current Content: " + editor.getContent());

        // Restore previous state
        Memento previousState = caretaker.undo();
        editor.restoreState(previousState);

        System.out.println("After Undo: " + editor.getContent());

        // Restore earlier state
        previousState = caretaker.undo();
        editor.restoreState(previousState);

        System.out.println("After Second Undo: " + editor.getContent());
    }
}
