/*
 * Question: Serialize book details to JSON and save them in a temporary file.
 * Input: Book Clean Code by Robert C. Martin, 2008.
 * Expected output: JSON with title, author and year
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class WriteBookAsJson {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        java.nio.file.Path file = java.nio.file.Files.createTempFile("bridgelabz-book-", ".json");
        try {
            var book = mapper.createObjectNode();
            book.put("title", "Clean Code");
            book.put("author", "Robert C. Martin");
            book.put("year", 2008);
            // Jackson writes a structured JSON object to disk.
            mapper.writerWithDefaultPrettyPrinter().writeValue(file.toFile(), book);
            // Read back the saved JSON to confirm the output.
            System.out.println(mapper.readTree(file.toFile()).toString());
        } finally {
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
