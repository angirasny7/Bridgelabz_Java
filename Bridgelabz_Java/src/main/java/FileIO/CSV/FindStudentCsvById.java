/*
 * Question: Search student records using ID 2.
 * Input: Student CSV with columns id,name,department,marks; four sample rows.
 * Expected output: 2,Ravi,ECE,35
 * Note: The sample is self-contained so this example can run independently.
 */
package CSV;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FindStudentCsvById {
    public static void main(String[] args) throws Exception {
        // Use a temporary CSV file rather than relying on a local machine path.
        Path file = Files.createTempFile("bridgelabz-students-", ".csv");
        try {
            // First row is the header; subsequent rows are student data.
            Files.write(file, List.of(
                    "id,name,department,marks",
                    "1,Asha,CSE,85",
                    "2,Ravi,ECE,35",
                    "3,Neha,CSE,90",
                    "4,Isha,EEE,60"), StandardCharsets.UTF_8);
            List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
            String searchId = "2";
            boolean found = false;
            for (int i = 1; i < lines.size(); i++) {
                String[] fields = lines.get(i).split(",", -1);
                if (searchId.equals(fields[0])) {
                    System.out.println(lines.get(i));
                    found = true;
                    break;
                }
            }
            if (!found) System.out.println("Student not found");
        } finally {
            // Always remove the generated input file.
            Files.deleteIfExists(file);
        }
    }
}
