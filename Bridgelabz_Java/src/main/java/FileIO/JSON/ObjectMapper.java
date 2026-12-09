/*
 * Question: Convert JSON to a Java Map and back to JSON.
 * Input: {"city":"Mumbai","population":21000000}
 * Expected output: Mumbai; serialized JSON object
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ObjectMapper {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        // Convert JSON into a standard Java map.
        java.util.Map<?, ?> city = mapper.readValue(
                "{\"city\":\"Mumbai\",\"population\":21000000}", java.util.Map.class);
        System.out.println(city.get("city"));
        // Serialize the map into valid JSON again.
        System.out.println(mapper.writeValueAsString(city));
    }
}
