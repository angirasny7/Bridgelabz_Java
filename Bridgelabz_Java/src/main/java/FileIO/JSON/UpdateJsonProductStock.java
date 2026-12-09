/*
 * Question: Increase the stock of a named product.
 * Input: [{"name":"pen","stock":5},{"name":"book","stock":3}]
 * Expected output: [{"name":"pen","stock":7},{"name":"book","stock":3}]
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class UpdateJsonProductStock {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        var products = (com.fasterxml.jackson.databind.node.ArrayNode)
                mapper.readTree("[{\"name\":\"pen\",\"stock\":5},{\"name\":\"book\",\"stock\":3}]");
        // Find the pen and increase its stock by two units.
        for (JsonNode product : products) {
            if ("pen".equals(product.path("name").asText())) {
                ((com.fasterxml.jackson.databind.node.ObjectNode) product)
                        .put("stock", product.path("stock").asInt() + 2);
            }
        }
        System.out.println(mapper.writeValueAsString(products));
    }
}
