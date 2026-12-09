/*
 * Question: Read and print student name, department, and marks.
 * Input: {"name":"Asha","department":"CSE","marks":85}
 * Expected output: Asha | CSE | 85
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonStudentDetails {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        JsonNode student = mapper.readTree("{\"name\":\"Asha\",\"department\":\"CSE\",\"marks\":85}");
        // The path method safely accesses fields of the JSON object.
        System.out.println(student.path("name").asText() + " | "
                + student.path("department").asText() + " | "
                + student.path("marks").asInt());
    }
}
