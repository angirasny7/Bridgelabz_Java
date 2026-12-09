/*
 * Question: Convert a Java car object to JSON.
 * Input: Car brand Tata; model Nexon; year 2025.
 * Expected output: JSON containing brand, model and year
 * Note: The sample is self-contained so this example can run independently.
 */
package JSON;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ObjectCar {
    public static void main(String[] args) throws Exception {
        // ObjectMapper reads JSON text and creates or updates JSON values.
        ObjectMapper mapper = new ObjectMapper();
        // A map is a simple Java object representation for serialization.
        java.util.Map<String, Object> car = new java.util.LinkedHashMap<>();
        car.put("brand", "Tata");
        car.put("model", "Nexon");
        car.put("year", 2025);
        System.out.println(mapper.writeValueAsString(car));
    }
}
