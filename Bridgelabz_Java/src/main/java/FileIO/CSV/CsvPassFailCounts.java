/*
 * Question: Count passing students (marks at least 40) and failing students.
 * Input: Student CSV with columns id,name,department,marks; four sample rows.
 * Expected output: Pass: 3, Fail: 1
 * Note: The sample is self-contained so this example can run independently.
 */
package CSV;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvPassFailCounts {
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
            int pass = 0;
            int fail = 0;
            for (int i = 1; i < lines.size(); i++) {
                int marks = Integer.parseInt(lines.get(i).split(",", -1)[3]);
                if (marks >= 40) pass++;
                else fail++;
            }
            System.out.println("Pass: " + pass + ", Fail: " + fail);
        } finally {
            // Always remove the generated input file.
            Files.deleteIfExists(file);
        }
    }
}
