
package FileIO;

/*
 * Address Book System
 * Manage multiple address books and contacts.
 * Supports adding, editing, deleting, searching, sorting,
 * grouping, counting, and saving/loading contacts using File I/O.
 */

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class AddressBookMain {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<String, AddressBook> addressBooks = new LinkedHashMap<>();
    private static final String FILE_NAME = "addressbooks.txt";

    // UC1: Contact class containing person details
    static class Contact {
        private String firstName;
        private String lastName;
        private String address;
        private String city;
        private String state;
        private String zip;
        private String phoneNumber;
        private String email;

        public Contact(String firstName, String lastName, String address,
                       String city, String state, String zip,
                       String phoneNumber, String email) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.address = address;
            this.city = city;
            this.state = state;
            this.zip = zip;
            this.phoneNumber = phoneNumber;
            this.email = email;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String getFullName() {
            return firstName + " " + lastName;
        }

        public String getAddress() {
            return address;
        }

        public String getCity() {
            return city;
        }

        public String getState() {
            return state;
        }

        public String getZip() {
            return zip;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public String getEmail() {
            return email;
        }

        public void updateContact(String address, String city, String state,
                                  String zip, String phoneNumber, String email) {
            this.address = address;
            this.city = city;
            this.state = state;
            this.zip = zip;
            this.phoneNumber = phoneNumber;
            this.email = email;
        }

        // UC7: Check duplicate contacts using person name
        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (!(obj instanceof Contact)) {
                return false;
            }

            Contact contact = (Contact) obj;

            return getFullName().equalsIgnoreCase(contact.getFullName());
        }

        @Override
        public int hashCode() {
            return getFullName().toLowerCase().hashCode();
        }

        // UC11: Display contact details
        @Override
        public String toString() {
            return "\nName: " + getFullName()
                    + "\nAddress: " + address
                    + "\nCity: " + city
                    + "\nState: " + state
                    + "\nZIP: " + zip
                    + "\nPhone: " + phoneNumber
                    + "\nEmail: " + email
                    + "\n----------------------------";
        }
    }

    // UC2-UC5: AddressBook class manages multiple contacts
    static class AddressBook {
        private final List<Contact> contacts = new ArrayList<>();

        // UC2 and UC5: Add contact and prevent duplicates
        public boolean addContact(Contact contact) {
            boolean duplicate = contacts.stream()
                    .anyMatch(existing -> existing.equals(contact));

            if (duplicate) {
                System.out.println("Contact already exists!");
                return false;
            }

            contacts.add(contact);
            System.out.println("Contact added successfully!");
            return true;
        }

        // UC3: Edit contact using person's name
        public boolean editContact(String name) {
            Optional<Contact> result = contacts.stream()
                    .filter(c -> c.getFullName().equalsIgnoreCase(name))
                    .findFirst();

            if (!result.isPresent()) {
                System.out.println("Contact not found!");
                return false;
            }

            Contact contact = result.get();

            System.out.println("Enter updated details:");

            System.out.print("Address: ");
            String address = scanner.nextLine();

            System.out.print("City: ");
            String city = scanner.nextLine();

            System.out.print("State: ");
            String state = scanner.nextLine();

            System.out.print("ZIP: ");
            String zip = scanner.nextLine();

            System.out.print("Phone Number: ");
            String phone = scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            contact.updateContact(address, city, state, zip, phone, email);

            System.out.println("Contact updated successfully!");
            return true;
        }

        // UC4: Delete contact using person's name
        public boolean deleteContact(String name) {
            boolean removed = contacts.removeIf(
                    c -> c.getFullName().equalsIgnoreCase(name)
            );

            if (removed) {
                System.out.println("Contact deleted successfully!");
            } else {
                System.out.println("Contact not found!");
            }

            return removed;
        }

        public List<Contact> getContacts() {
            return contacts;
        }

        // Display all contacts
        public void displayContacts() {
            if (contacts.isEmpty()) {
                System.out.println("No contacts available!");
                return;
            }

            contacts.forEach(System.out::println);
        }
    }

    // UC1: Create contact using console input
    private static Contact createContact() {
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Address: ");
        String address = scanner.nextLine();

        System.out.print("City: ");
        String city = scanner.nextLine();

        System.out.print("State: ");
        String state = scanner.nextLine();

        System.out.print("ZIP: ");
        String zip = scanner.nextLine();

        System.out.print("Phone Number: ");
        String phone = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        return new Contact(firstName, lastName, address, city,
                state, zip, phone, email);
    }

    // UC6: Create and manage multiple address books
    private static void createAddressBook() {
        System.out.print("Enter Address Book Name: ");
        String name = scanner.nextLine();

        if (addressBooks.containsKey(name)) {
            System.out.println("Address Book already exists!");
            return;
        }

        addressBooks.put(name, new AddressBook());
        System.out.println("Address Book created successfully!");
    }

    // Select an address book
    private static AddressBook selectAddressBook() {
        System.out.print("Enter Address Book Name: ");
        String name = scanner.nextLine();

        AddressBook book = addressBooks.get(name);

        if (book == null) {
            System.out.println("Address Book not found!");
        }

        return book;
    }

    // UC8: Search contacts by city across all address books
    private static void searchByCity() {
        System.out.print("Enter City: ");
        String city = scanner.nextLine();

        List<Contact> results = addressBooks.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .filter(c -> c.getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());

        displaySearchResults(results);
    }

    // UC8: Search contacts by state across all address books
    private static void searchByState() {
        System.out.print("Enter State: ");
        String state = scanner.nextLine();

        List<Contact> results = addressBooks.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .filter(c -> c.getState().equalsIgnoreCase(state))
                .collect(Collectors.toList());

        displaySearchResults(results);
    }

    private static void displaySearchResults(List<Contact> results) {
        if (results.isEmpty()) {
            System.out.println("No matching contacts found!");
            return;
        }

        results.forEach(System.out::println);
    }

    // UC9: Group contacts by city
    private static void groupByCity() {
        Map<String, List<Contact>> cityMap = getAllContacts().stream()
                .collect(Collectors.groupingBy(Contact::getCity));

        cityMap.forEach((city, contacts) -> {
            System.out.println("\nCity: " + city);
            contacts.forEach(System.out::println);
        });
    }

    // UC9: Group contacts by state
    private static void groupByState() {
        Map<String, List<Contact>> stateMap = getAllContacts().stream()
                .collect(Collectors.groupingBy(Contact::getState));

        stateMap.forEach((state, contacts) -> {
            System.out.println("\nState: " + state);
            contacts.forEach(System.out::println);
        });
    }

    // UC10: Count contacts by city
    private static void countByCity() {
        Map<String, Long> cityCount = getAllContacts().stream()
                .collect(Collectors.groupingBy(
                        Contact::getCity,
                        Collectors.counting()
                ));

        cityCount.forEach((city, count) ->
                System.out.println(city + " : " + count + " contacts"));
    }

    // UC10: Count contacts by state
    private static void countByState() {
        Map<String, Long> stateCount = getAllContacts().stream()
                .collect(Collectors.groupingBy(
                        Contact::getState,
                        Collectors.counting()
                ));

        stateCount.forEach((state, count) ->
                System.out.println(state + " : " + count + " contacts"));
    }

    // UC11: Sort contacts alphabetically by name
    private static void sortByName() {
        List<Contact> sorted = getAllContacts().stream()
                .sorted(Comparator.comparing(
                        Contact::getFullName,
                        String.CASE_INSENSITIVE_ORDER
                ))
                .collect(Collectors.toList());

        displaySearchResults(sorted);
    }

    // UC12: Sort contacts by city, state or ZIP
    private static void sortContacts() {
        System.out.println("1. Sort by City");
        System.out.println("2. Sort by State");
        System.out.println("3. Sort by ZIP");

        int choice = readChoice();

        Comparator<Contact> comparator;

        switch (choice) {
            case 1:
                comparator = Comparator.comparing(
                        Contact::getCity,
                        String.CASE_INSENSITIVE_ORDER
                );
                break;

            case 2:
                comparator = Comparator.comparing(
                        Contact::getState,
                        String.CASE_INSENSITIVE_ORDER
                );
                break;

            case 3:
                comparator = Comparator.comparing(Contact::getZip);
                break;

            default:
                System.out.println("Invalid choice!");
                return;
        }

        List<Contact> sorted = getAllContacts().stream()
                .sorted(comparator)
                .collect(Collectors.toList());

        displaySearchResults(sorted);
    }

    // Get contacts from all address books
    private static List<Contact> getAllContacts() {
        return addressBooks.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .collect(Collectors.toList());
    }

    // UC13: Write all address books and contacts to a file
    private static void writeToFile() {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Map.Entry<String, AddressBook> entry : addressBooks.entrySet()) {

                String bookName = entry.getKey();

                for (Contact c : entry.getValue().getContacts()) {
                    writer.write(String.join("|",
                            encode(bookName),
                            encode(c.getFirstName()),
                            encode(c.getLastName()),
                            encode(c.getAddress()),
                            encode(c.getCity()),
                            encode(c.getState()),
                            encode(c.getZip()),
                            encode(c.getPhoneNumber()),
                            encode(c.getEmail())
                    ));

                    writer.newLine();
                }
            }

            System.out.println("Address Books saved successfully!");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // Escape special characters used as file delimiters
    private static String encode(String value) {
        return value.replace("\\", "\\\\")
                .replace("|", "\\|")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    // Decode values read from the file
    private static String[] decodeLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean escaped = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (escaped) {
                if (ch == 'n') {
                    field.append('\n');
                } else if (ch == 'r') {
                    field.append('\r');
                } else {
                    field.append(ch);
                }
                escaped = false;
            } else if (ch == '\\') {
                escaped = true;
            } else if (ch == '|') {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(ch);
            }
        }

        if (escaped) {
            field.append('\\');
        }

        fields.add(field.toString());

        return fields.toArray(new String[0]);
    }

    // UC13: Read address books and contacts from a file
    private static void readFromFile() {
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            int count = 0;

            while ((line = reader.readLine()) != null) {
                String[] data = decodeLine(line);

                if (data.length != 9) {
                    System.out.println("Skipping invalid record.");
                    continue;
                }

                String bookName = data[0];

                AddressBook book = addressBooks.computeIfAbsent(
                        bookName, key -> new AddressBook()
                );

                Contact contact = new Contact(
                        data[1], data[2], data[3],
                        data[4], data[5], data[6],
                        data[7], data[8]
                );

                if (book.addContact(contact)) {
                    count++;
                }
            }

            System.out.println("Address Books loaded successfully!");
            System.out.println("Total contacts loaded: " + count);

        } catch (FileNotFoundException e) {
            System.out.println("Address Book file does not exist yet!");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Read menu choice safely
    private static int readChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Main menu
    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("     WELCOME TO ADDRESS BOOK");
        System.out.println("=================================");

        boolean running = true;

        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Create Address Book");
            System.out.println("2. Add Contact");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display Contacts");
            System.out.println("6. Search by City");
            System.out.println("7. Search by State");
            System.out.println("8. View Contacts Grouped by City");
            System.out.println("9. View Contacts Grouped by State");
            System.out.println("10. Count Contacts by City");
            System.out.println("11. Count Contacts by State");
            System.out.println("12. Sort Contacts by Name");
            System.out.println("13. Sort Contacts by City, State or ZIP");
            System.out.println("14. Save Address Books to File");
            System.out.println("15. Load Address Books from File");
            System.out.println("16. Display All Address Books");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = readChoice();

            switch (choice) {

                case 1:
                    // UC6
                    createAddressBook();
                    break;

                case 2:
                    // UC2 and UC5
                    AddressBook addBook = selectAddressBook();

                    if (addBook != null) {
                        Contact contact = createContact();
                        addBook.addContact(contact);
                    }
                    break;

                case 3:
                    // UC3
                    AddressBook editBook = selectAddressBook();

                    if (editBook != null) {
                        System.out.print("Enter person's full name: ");
                        editBook.editContact(scanner.nextLine());
                    }
                    break;

                case 4:
                    // UC4
                    AddressBook deleteBook = selectAddressBook();

                    if (deleteBook != null) {
                        System.out.print("Enter person's full name: ");
                        deleteBook.deleteContact(scanner.nextLine());
                    }
                    break;

                case 5:
                    AddressBook displayBook = selectAddressBook();

                    if (displayBook != null) {
                        displayBook.displayContacts();
                    }
                    break;

                case 6:
                    // UC8
                    searchByCity();
                    break;

                case 7:
                    // UC8
                    searchByState();
                    break;

                case 8:
                    // UC9
                    groupByCity();
                    break;

                case 9:
                    // UC9
                    groupByState();
                    break;

                case 10:
                    // UC10
                    countByCity();
                    break;

                case 11:
                    // UC10
                    countByState();
                    break;

                case 12:
                    // UC11
                    sortByName();
                    break;

                case 13:
                    // UC12
                    sortContacts();
                    break;

                case 14:
                    // UC13
                    writeToFile();
                    break;

                case 15:
                    // UC13
                    readFromFile();
                    break;

                case 16:
                    // UC6
                    if (addressBooks.isEmpty()) {
                        System.out.println("No Address Books available!");
                    } else {
                        System.out.println("Available Address Books:");

                        addressBooks.keySet().forEach(System.out::println);
                    }
                    break;

                case 0:
                    running = false;
                    System.out.println("Thank you for using Address Book!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        scanner.close();
    }
}
