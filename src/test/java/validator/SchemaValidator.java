package validator;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;

import java.io.InputStream;
import java.util.Set;

public class SchemaValidator {

    public static void validate(String responseBody, String schemaClasspath) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        JsonNode jsonNode = mapper.readTree(responseBody);

        try (InputStream schemaStream =
                     SchemaValidator.class.getClassLoader().getResourceAsStream(schemaClasspath)) {

            if (schemaStream == null) {
                throw new IllegalArgumentException("Schema not found on classpath: " + schemaClasspath);
            }

            JsonNode schemaNode = mapper.readTree(schemaStream);

            JsonSchemaFactory factory =
                    JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V4);

            JsonSchema schema = factory.getSchema(schemaNode);

            Set<ValidationMessage> errors = schema.validate(jsonNode);

            if (!errors.isEmpty()) {
                throw new RuntimeException(errors.toString());
            }
        }
    }
}
