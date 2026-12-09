/*
 * Question: Find the student with the highest marks.
 * Input: Student CSV with columns id,name,department,marks; four sample rows.
 * Expected output: Neha: 90
 * Note: The sample is self-contained so this example can run independently.
 */
package CSV;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvTopStudent {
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
            String topperName = "";
            int highest = Integer.MIN_VALUE;
            for (int i = 1; i < lines.size(); i++) {
                String[] fields = lines.get(i).split(",", -1);
                int marks = Integer.parseInt(fields[3]);
                if (marks > highest) {
                    highest = marks;
                    topperName = fields[1];
                }
            }
            System.out.println(topperName + ": " + highest);
        } finally {
            // Always remove the generated input file.
            Files.deleteIfExists(file);
        }
    }
}
