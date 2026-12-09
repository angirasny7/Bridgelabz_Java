/*
 * Question: Print students with passing marks from a JSON array.
 * Input: Asha 85, Ravi 35, Neha 90.
 * Expected output: Asha; Neha
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonPassList {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        JsonNode students = mapper.readTree("[{\"name\":\"Asha\",\"marks\":85},{\"name\":\"Ravi\",\"marks\":35},{\"name\":\"Neha\",\"marks\":90}]");
        // Pass marks are set to 40 for this example.
        for (JsonNode student : students) {
            if (student.path("marks").asInt() >= 40) {
                System.out.println(student.path("name").asText());
            }
        }
    }
}
