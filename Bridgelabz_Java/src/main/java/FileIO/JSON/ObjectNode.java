/*
 * Question: Create and modify a JSON object.
 * Input: Product pen, price 10.
 * Expected output: {"product":"pen","price":12}
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ObjectNode {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        var product = mapper.createObjectNode();
        product.put("product", "pen");
        product.put("price", 10);
        // An ObjectNode permits updating a field in place.
        product.put("price", 12);
        System.out.println(mapper.writeValueAsString(product));
    }
}
