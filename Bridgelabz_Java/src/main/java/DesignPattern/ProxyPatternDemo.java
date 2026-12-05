
package DesignPattern;

/*
 * Pattern 12: Proxy Pattern
 * Controls access to file operations based on user role.
 */

public class ProxyPatternDemo {

    // FileService interface
    interface FileService {
        void accessFile(String fileName);
    }

    // Real file service
    static class RealFileService implements FileService {

        @Override
        public void accessFile(String fileName) {
            System.out.println("Accessing file: " + fileName);
        }
    }

    // Proxy class controls access
    static class FileAccessProxy implements FileService {

        private RealFileService realFileService;
        private String userRole;

        public FileAccessProxy(String userRole) {
            this.userRole = userRole;
            realFileService = new RealFileService();
        }

        @Override
        public void accessFile(String fileName) {

            if (userRole.equalsIgnoreCase("Admin")) {

                System.out.println("Access granted.");
                realFileService.accessFile(fileName);

            } else {

                System.out.println("Access denied. Admin role required.");
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        // Admin user
        FileService admin =
                new FileAccessProxy("Admin");

        admin.accessFile("confidential.txt");

        System.out.println();

        // Normal user
        FileService user =
                new FileAccessProxy("User");

        user.accessFile("confidential.txt");
    }
}
