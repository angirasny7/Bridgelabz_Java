/*
 * Question: Read fields from a JSON object using Jackson tree nodes.
 * Input: {"name":"Ravi","age":21}
 * Expected output: Ravi is 21
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonNode {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        // Use a fully-qualified type because this exercise class is also named JsonNode.
        com.fasterxml.jackson.databind.JsonNode student =
                mapper.readTree("{\"name\":\"Ravi\",\"age\":21}");
        System.out.println(student.path("name").asText() + " is " + student.path("age").asInt());
    }
}
