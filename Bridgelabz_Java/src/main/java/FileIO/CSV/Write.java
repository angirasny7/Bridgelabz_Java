/*
 * Question: Write student rows to a CSV file and read them back.
 * Input: Three sample student rows.
 * Expected output: Header and three student data rows
 * Note: The sample is self-contained so this example can run independently.
 */
package CSV;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Write {
    public static void main(String[] args) throws Exception {
        Path file = Files.createTempFile("bridgelabz-written-students-", ".csv");
        try {
            // This small demonstration contains no embedded commas or quoted CSV fields.
            List<String> records = List.of(
                    "id,name,department,marks",
                    "1,Asha,CSE,85",
                    "2,Ravi,ECE,35",
                    "3,Neha,CSE,90");
            // Create the file and write UTF-8 text.
            Files.write(file, records, StandardCharsets.UTF_8);
            // Verify the write operation by reading the content back.
            Files.readAllLines(file, StandardCharsets.UTF_8).forEach(System.out::println);
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
