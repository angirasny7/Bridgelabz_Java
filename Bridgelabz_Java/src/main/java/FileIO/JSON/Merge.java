/*
 * Question: Merge two simple JSON objects.
 * Input: {"name":"Asha","department":"CSE"} and {"marks":85,"department":"IT"}
 * Expected output: {"name":"Asha","department":"IT","marks":85}
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Merge {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        var original = (com.fasterxml.jackson.databind.node.ObjectNode)
                mapper.readTree("{\"name\":\"Asha\",\"department\":\"CSE\"}");
        var updates = (com.fasterxml.jackson.databind.node.ObjectNode)
                mapper.readTree("{\"marks\":85,\"department\":\"IT\"}");
        // A shallow merge overwrites matching top-level properties.
        original.setAll(updates);
        System.out.println(mapper.writeValueAsString(original));
    }
}
