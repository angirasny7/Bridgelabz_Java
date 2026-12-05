
package DesignPattern;

import java.util.HashMap;
import java.util.Map;

/*
 * Pattern 11: Flyweight Pattern
 * Reuse common Font objects to reduce memory usage.
 */

public class FlyweightPatternDemo {

    // Shared Font class
    static class Font {

        private String fontName;
        private int size;
        private String color;

        public Font(String fontName, int size, String color) {
            this.fontName = fontName;
            this.size = size;
            this.color = color;
        }

        public void display(int position) {
            System.out.println(
                    "Font: " + fontName +
                            ", Size: " + size +
                            ", Color: " + color +
                            ", Position: " + position
            );
        }
    }

    // FontFactory reuses existing Font objects
    static class FontFactory {

        private static Map<String, Font> fonts = new HashMap<>();

        public static Font getFont(
                String fontName, int size, String color) {

            String key = fontName + "-" + size + "-" + color;

            if (!fonts.containsKey(key)) {
                fonts.put(key, new Font(fontName, size, color));
                System.out.println("Creating new Font: " + key);
            } else {
                System.out.println("Reusing Font: " + key);
            }

            return fonts.get(key);
        }
    }

    // Character class stores unique position
    static class Character {

        private int position;
        private Font font;

        public Character(int position, Font font) {
            this.position = position;
            this.font = font;
        }

        public void display() {
            font.display(position);
        }
    }

    // Main method
    public static void main(String[] args) {

        // Get shared Font objects
        Font font1 = FontFactory.getFont("Arial", 12, "Black");
        Font font2 = FontFactory.getFont("Arial", 12, "Black");
        Font font3 = FontFactory.getFont("Times New Roman", 14, "Blue");

        // Create characters with unique positions
        Character character1 = new Character(1, font1);
        Character character2 = new Character(2, font2);
        Character character3 = new Character(3, font3);

        System.out.println("\nCharacter Details:");

        character1.display();
        character2.display();
        character3.display();

        // Verify shared Font object
        System.out.println("\nAre first two Font objects same? "
                + (font1 == font2));
    }
}
