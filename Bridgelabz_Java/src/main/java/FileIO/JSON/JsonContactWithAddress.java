/*
 * Question: Build a nested JSON contact containing an address.
 * Input: Name Asha; city Chennai; postal code 600001.
 * Expected output: {"name":"Asha","address":{"city":"Chennai","pincode":600001}}
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonContactWithAddress {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        // An ObjectNode represents a JSON object that can be edited.
        var contact = mapper.createObjectNode();
        contact.put("name", "Asha");
        var address = contact.putObject("address");
        address.put("city", "Chennai");
        address.put("pincode", 600001);
        System.out.println(mapper.writeValueAsString(contact));
    }
}
