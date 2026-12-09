/*
 * Question: Check if JSON text is syntactically valid.
 * Input: {"student":"Neha","marks":90}
 * Expected output: Valid JSON
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Validate {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        String json = "{\"student\":\"Neha\",\"marks\":90}";
        // Jackson throws an exception when JSON syntax is malformed.
        try {
            mapper.readTree(json);
            System.out.println("Valid JSON");
        } catch (com.fasterxml.jackson.core.JsonProcessingException exception) {
            System.out.println("Invalid JSON: " + exception.getOriginalMessage());
        }
    }
}
