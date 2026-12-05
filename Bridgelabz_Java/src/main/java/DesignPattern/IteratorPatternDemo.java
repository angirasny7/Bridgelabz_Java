
package DesignPattern;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;

/*
 * Pattern 16: Iterator Pattern
 * Traverse a collection of names using a custom iterator.
 */

public class IteratorPatternDemo {

    // NameRepository stores names
    static class NameRepository {

        private List<String> names = new ArrayList<>();

        public NameRepository() {
            names.add("Rahul");
            names.add("Priya");
            names.add("Aman");
            names.add("Neha");
        }

        // Return custom iterator
        public NameIterator getIterator() {
            return new NameIterator(names);
        }
    }

    // Custom Iterator
    static class NameIterator implements Iterator<String> {

        private List<String> names;
        private int index = 0;

        public NameIterator(List<String> names) {
            this.names = names;
        }

        @Override
        public boolean hasNext() {
            return index < names.size();
        }

        @Override
        public String next() {
            return names.get(index++);
        }
    }

    // Main method
    public static void main(String[] args) {

        NameRepository repository = new NameRepository();

        // Get iterator
        NameIterator iterator = repository.getIterator();

        System.out.println("Names in Repository:");

        // Traverse collection
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
