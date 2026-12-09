/*
 * Question: Check required product fields and valid values.
 * Input: {"name":"Notebook","price":45,"stock":12}
 * Expected output: Valid product
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ValidateJsonProductFields {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        JsonNode product = mapper.readTree("{\"name\":\"Notebook\",\"price\":45,\"stock\":12}");
        // Validate types as well as presence to reject malformed product data.
        boolean valid = product.hasNonNull("name")
                && product.path("name").isTextual()
                && !product.path("name").asText().isBlank()
                && product.path("price").isNumber()
                && product.path("price").asDouble() > 0
                && product.path("stock").isIntegralNumber()
                && product.path("stock").asInt() >= 0;
        System.out.println(valid ? "Valid product" : "Invalid product");
    }
}
