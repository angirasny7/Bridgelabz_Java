/*
 * Question: Count the number of orders for each status.
 * Input: [{"status":"paid"},{"status":"paid"},{"status":"pending"}]
 * Expected output: {paid=2, pending=1}
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CountJsonOrdersByStatus {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        // Parse a JSON array into a tree of JsonNode objects.
        JsonNode orders = mapper.readTree("[{\"status\":\"paid\"},{\"status\":\"paid\"},{\"status\":\"pending\"}]");
        java.util.Map<String, Integer> counts = new java.util.LinkedHashMap<>();
        for (JsonNode order : orders) {
            String status = order.path("status").asText();
            // Merge adds one to an existing status or initializes its count.
            counts.merge(status, 1, Integer::sum);
        }
        System.out.println(counts);
    }
}
