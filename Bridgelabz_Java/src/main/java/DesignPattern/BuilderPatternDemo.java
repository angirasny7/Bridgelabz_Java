
package DesignPattern;

/*
 * Pattern 4: Builder Pattern
 * Creates a User object step by step using a Builder.
 */

public class BuilderPatternDemo {

    // User class
    static class User {

        private String name;
        private int age;
        private String email;
        private String city;

        // Private constructor
        private User(Builder builder) {
            this.name = builder.name;
            this.age = builder.age;
            this.email = builder.email;
            this.city = builder.city;
        }

        // Display user details
        public void displayDetails() {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Email: " + email);
            System.out.println("City: " + city);
        }

        // Static inner Builder class
        static class Builder {

            private String name;
            private int age;
            private String email;
            private String city;

            // Set name
            public Builder setName(String name) {
                this.name = name;
                return this;
            }

            // Set age
            public Builder setAge(int age) {
                this.age = age;
                return this;
            }

            // Set email
            public Builder setEmail(String email) {
                this.email = email;
                return this;
            }

            // Set city
            public Builder setCity(String city) {
                this.city = city;
                return this;
            }

            // Build and return User object
            public User build() {
                return new User(this);
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create User object using Builder
        User user = new User.Builder()
                .setName("Rahul")
                .setAge(22)
                .setEmail("rahul@example.com")
                .setCity("Chennai")
                .build();

        // Display user details
        user.displayDetails();
    }
}
