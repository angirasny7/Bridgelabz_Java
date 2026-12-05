
package FileIO;

/*
 * Problem Description:
 * Implement an Employee Payroll Service using Java File IO.
 * Perform console operations, file management, directory monitoring,
 * payroll storage, record counting, and payroll analysis.
 */

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;

import static java.nio.file.StandardWatchEventKinds.*;

public class EmployeePayrollService {

    private static final String PAYROLL_FILE = "payroll-file.txt";
    private static final String DEMO_DIRECTORY = "FileIO_Demo";

    private static final List<EmployeePayroll> employeePayrollList =
            new ArrayList<>();

    // Employee Payroll Model
    static class EmployeePayroll {

        private int id;
        private String name;
        private double salary;

        public EmployeePayroll(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }

        @Override
        public String toString() {
            return "ID: " + id +
                    ", Name: " + name +
                    ", Salary: " + salary;
        }
    }

    // Main Method
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== EMPLOYEE PAYROLL SERVICE =====");

        // UC1: Read and display employee payroll
        readEmployeePayrollData(scanner);
        writeEmployeePayrollData();

        // UC2: Demonstrate file operations
        performFileOperations();

        // UC3: Watch directory and subdirectories
        System.out.println("\nPress Enter after testing file changes "
                + "inside " + DEMO_DIRECTORY + " to stop watching.");

        watchDirectory(scanner);

        // UC4: Store employee payroll in a file
        writePayrollToFile();

        // UC5: Print payroll records and count entries
        printAndCountPayrollData();

        // UC6: Read payroll file and perform analysis
        analyzePayrollData();

        System.out.println("\n===== PROGRAM COMPLETED =====");

        scanner.close();
    }

    // UC1: Read employee payroll information from console
    private static void readEmployeePayrollData(Scanner scanner) {

        System.out.println("\n===== UC1: EMPLOYEE PAYROLL INPUT =====");

        int count = readPositiveInteger(scanner,
                "Enter number of employees: ");

        for (int i = 0; i < count; i++) {

            System.out.println("\nEnter details of Employee " + (i + 1));

            int id = readPositiveInteger(scanner, "Enter Employee ID: ");

            System.out.print("Enter Employee Name: ");
            String name = scanner.nextLine().trim();

            while (name.isEmpty() || name.contains("|")) {
                System.out.print("Enter a valid employee name: ");
                name = scanner.nextLine().trim();
            }

            double salary = readPositiveDouble(scanner,
                    "Enter Employee Salary: ");

            employeePayrollList.add(
                    new EmployeePayroll(id, name, salary)
            );
        }
    }

    // Display employee payroll information
    private static void writeEmployeePayrollData() {

        System.out.println("\nEmployee Payroll Roster:");

        for (EmployeePayroll employee : employeePayrollList) {
            System.out.println(employee);
        }
    }

    // UC2: Demonstrate Java File Operations
    private static void performFileOperations() {

        System.out.println("\n===== UC2: FILE OPERATIONS =====");

        Path directory = Paths.get(DEMO_DIRECTORY);
        Path testFile = directory.resolve("test.txt");
        Path emptyFile = directory.resolve("empty.txt");

        try {

            // Check whether a file exists
            System.out.println("\nChecking file existence:");

            System.out.println("Payroll file exists: "
                    + Files.exists(Paths.get(PAYROLL_FILE)));

            // Create directory
            Files.createDirectories(directory);

            System.out.println("Directory created: "
                    + Files.exists(directory));

            // Create a test file
            Files.writeString(testFile, "Temporary test data");

            // Delete file and verify
            Files.deleteIfExists(testFile);

            System.out.println("Test file deleted: "
                    + Files.notExists(testFile));

            // Create an empty file
            Files.createFile(emptyFile);

            System.out.println("Empty file created: "
                    + Files.exists(emptyFile));

            // List files and directories
            System.out.println("\nListing directory contents:");

            try (Stream<Path> paths = Files.list(directory)) {

                paths.forEach(path ->
                        System.out.println(path.getFileName()));
            }

            // List files with a specific extension
            System.out.println("\nListing .txt files:");

            try (Stream<Path> paths = Files.walk(directory)) {

                paths.filter(Files::isRegularFile)
                        .filter(path -> path.toString().endsWith(".txt"))
                        .forEach(System.out::println);
            }

        } catch (IOException e) {

            System.out.println("File operation error: "
                    + e.getMessage());
        }
    }

    // UC3: Watch directory and its subdirectories
    private static void watchDirectory(Scanner scanner) {

        System.out.println("\n===== UC3: DIRECTORY WATCH SERVICE =====");

        Path directory = Paths.get(DEMO_DIRECTORY);

        try {
            Files.createDirectories(directory);

            AtomicBoolean running = new AtomicBoolean(true);

            DirectoryWatcher watcher =
                    new DirectoryWatcher(directory, running);

            Thread watchThread = new Thread(watcher);

            watchThread.start();

            System.out.println("Watching directory: "
                    + directory.toAbsolutePath());

            System.out.println("Create, modify or delete files "
                    + "inside the directory to see events.");

            System.out.println("Press Enter to stop watching.");

            scanner.nextLine();

            running.set(false);
            watchThread.interrupt();
            watchThread.join();

            System.out.println("Directory watching stopped.");

        } catch (IOException | InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("Watch service error: "
                    + e.getMessage());
        }
    }

    // Directory Watcher implementation
    static class DirectoryWatcher implements Runnable {

        private final Path rootDirectory;
        private final AtomicBoolean running;

        DirectoryWatcher(Path rootDirectory,
                         AtomicBoolean running) {

            this.rootDirectory = rootDirectory;
            this.running = running;
        }

        // Register directory and all existing subdirectories
        private void registerAll(Path directory,
                                 WatchService watchService)
                throws IOException {

            try (Stream<Path> paths = Files.walk(directory)) {

                paths.filter(Files::isDirectory)
                        .forEach(path -> {

                            try {
                                path.register(
                                        watchService,
                                        ENTRY_CREATE,
                                        ENTRY_MODIFY,
                                        ENTRY_DELETE
                                );

                            } catch (IOException e) {

                                System.out.println(
                                        "Unable to register: " + path);
                            }
                        });
            }
        }

        @Override
        public void run() {

            try (WatchService watchService =
                         FileSystems.getDefault().newWatchService()) {

                registerAll(rootDirectory, watchService);

                while (running.get()) {

                    WatchKey key;

                    try {
                        key = watchService.poll(
                                500, java.util.concurrent.TimeUnit.MILLISECONDS);

                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }

                    if (key == null) {
                        continue;
                    }

                    Path watchedDirectory =
                            (Path) key.watchable();

                    for (WatchEvent<?> event : key.pollEvents()) {

                        WatchEvent.Kind<?> kind = event.kind();

                        if (kind == OVERFLOW) {
                            continue;
                        }

                        Path changedPath = watchedDirectory.resolve(
                                (Path) event.context());

                        System.out.println(
                                "Event: " + kind.name()
                                        + " | Path: " + changedPath
                        );

                        // Register newly created directories
                        if (kind == ENTRY_CREATE
                                && Files.isDirectory(changedPath)) {

                            try {
                                registerAll(changedPath, watchService);

                            } catch (IOException e) {

                                System.out.println(
                                        "Unable to register new directory.");
                            }
                        }
                    }

                    if (!key.reset()) {
                        break;
                    }
                }

            } catch (IOException e) {

                System.out.println("Watch service error: "
                        + e.getMessage());
            }
        }
    }

    // UC4: Write employee payroll records into a file
    private static void writePayrollToFile() {

        System.out.println("\n===== UC4: WRITE PAYROLL TO FILE =====");

        Path filePath = Paths.get(PAYROLL_FILE);

        try {

            try (BufferedWriter writer =
                         Files.newBufferedWriter(filePath)) {

                for (EmployeePayroll employee : employeePayrollList) {

                    writer.write(
                            employee.getId() + "|" +
                                    employee.getName() + "|" +
                                    employee.getSalary()
                    );

                    writer.newLine();
                }
            }

            System.out.println("Payroll data written successfully.");

            // Verify number of entries
            long count;

            try (Stream<String> lines = Files.lines(filePath)) {
                count = lines.count();
            }

            System.out.println("Number of entries written: " + count);

        } catch (IOException e) {

            System.out.println("Error writing payroll file: "
                    + e.getMessage());
        }
    }

    // UC5: Print payroll records and count entries
    private static void printAndCountPayrollData() {

        System.out.println("\n===== UC5: PRINT AND COUNT PAYROLL =====");

        Path filePath = Paths.get(PAYROLL_FILE);

        if (Files.notExists(filePath)) {

            System.out.println("Payroll file does not exist.");
            return;
        }

        int count = 0;

        System.out.println("\nEmployee Payroll Records:");

        try (Scanner fileScanner = new Scanner(filePath)) {

            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();

                if (!line.isBlank()) {

                    System.out.println(line);
                    count++;
                }
            }

            System.out.println("\nTotal Payroll Entries: " + count);

        } catch (IOException e) {

            System.out.println("Error reading payroll file: "
                    + e.getMessage());
        }
    }

    // UC6: Read payroll file and perform salary analysis
    private static void analyzePayrollData() {

        System.out.println("\n===== UC6: PAYROLL ANALYSIS =====");

        Path filePath = Paths.get(PAYROLL_FILE);

        if (Files.notExists(filePath)) {

            System.out.println("Payroll file does not exist.");
            return;
        }

        double totalSalary = 0;
        double highestSalary = Double.MIN_VALUE;
        double lowestSalary = Double.MAX_VALUE;

        int count = 0;

        try (Scanner fileScanner = new Scanner(filePath)) {

            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();

                if (line.isBlank()) {
                    continue;
                }

                String[] details = line.split("\\|");

                if (details.length != 3) {
                    continue;
                }

                double salary = Double.parseDouble(details[2]);

                totalSalary += salary;

                highestSalary = Math.max(highestSalary, salary);
                lowestSalary = Math.min(lowestSalary, salary);

                count++;
            }

            if (count == 0) {

                System.out.println("No payroll records available.");
                return;
            }

            double averageSalary = totalSalary / count;

            System.out.println("Total Employees: " + count);

            System.out.println("Total Salary: "
                    + totalSalary);

            System.out.println("Average Salary: "
                    + averageSalary);

            System.out.println("Highest Salary: "
                    + highestSalary);

            System.out.println("Lowest Salary: "
                    + lowestSalary);

        } catch (IOException | NumberFormatException e) {

            System.out.println("Error analyzing payroll data: "
                    + e.getMessage());
        }
    }

    // Helper method to read positive integer input
    private static int readPositiveInteger(Scanner scanner,
                                           String message) {

        while (true) {

            System.out.print(message);

            try {

                int value = Integer.parseInt(scanner.nextLine());

                if (value > 0) {
                    return value;
                }

                System.out.println("Enter a positive integer.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Enter an integer.");
            }
        }
    }

    // Helper method to read positive decimal input
    private static double readPositiveDouble(Scanner scanner,
                                             String message) {

        while (true) {

            System.out.print(message);

            try {

                double value = Double.parseDouble(scanner.nextLine());

                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }

                System.out.println("Enter a valid non-negative salary.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Enter a number.");
            }
        }
    }
}
