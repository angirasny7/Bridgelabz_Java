
package DesignPattern;

/*
 * Pattern 6: Adapter Pattern
 * Allows an old printer to work with a new printer interface.
 */

public class AdapterPatternDemo {

    // Existing old printer class
    static class OldPrinter {

        public void oldPrint() {
            System.out.println("Printing using the old printer.");
        }
    }

    // New printer interface
    interface NewPrinter {

        void print();
    }

    // Adapter connects OldPrinter with NewPrinter
    static class PrinterAdapter implements NewPrinter {

        private OldPrinter oldPrinter;

        public PrinterAdapter(OldPrinter oldPrinter) {
            this.oldPrinter = oldPrinter;
        }

        @Override
        public void print() {
            oldPrinter.oldPrint();
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create old printer object
        OldPrinter oldPrinter = new OldPrinter();

        // Pass old printer to adapter
        NewPrinter printer = new PrinterAdapter(oldPrinter);

        // Client uses the new interface
        printer.print();
    }
}
