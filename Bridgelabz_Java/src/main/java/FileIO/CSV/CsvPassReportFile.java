/*
 * Question: Create a separate CSV report with PASS or FAIL for each student.
 * Input: Student CSV with columns id,name,department,marks; four sample rows.
 * Expected output: id,name,result followed by four status rows
 * Note: The sample is self-contained so this example can run independently.
 */
package CSV;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvPassReportFile {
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
            Path report = Files.createTempFile("bridgelabz-pass-report-", ".csv");
            try {
                List<String> reportLines = new java.util.ArrayList<>();
                reportLines.add("id,name,result");
                for (int i = 1; i < lines.size(); i++) {
                    String[] fields = lines.get(i).split(",", -1);
                    String result = Integer.parseInt(fields[3]) >= 40 ? "PASS" : "FAIL";
                    reportLines.add(fields[0] + "," + fields[1] + "," + result);
                }
                // Save and display the generated CSV report.
                Files.write(report, reportLines, StandardCharsets.UTF_8);
                Files.readAllLines(report).forEach(System.out::println);
            } finally {
                Files.deleteIfExists(report);
            }
        } finally {
            // Always remove the generated input file.
            Files.deleteIfExists(file);
        }
    }
}
