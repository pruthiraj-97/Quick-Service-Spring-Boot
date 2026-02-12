package com.hashedin.huspark.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

public class PIIMaskingSerializer extends JsonSerializer<String> {

    @Override
    public void serialize(String value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        if (value == null) {
            gen.writeNull();
            return;
        }

        if (value.contains("@")) {
            // Email masking: u***@mail.com
            int atIndex = value.indexOf("@");
            if (atIndex > 1) {
                gen.writeString(value.substring(0, 1) + "***" + value.substring(atIndex));
            } else {
                gen.writeString("***" + value.substring(atIndex));
            }
        } else if (value.matches("\\d+")) {
            // Phone masking: ******1234
            if (value.length() > 4) {
                gen.writeString("*".repeat(value.length() - 4) + value.substring(value.length() - 4));
            } else {
                gen.writeString("*".repeat(value.length()));
            }
        } else {
            gen.writeString(value);
        }
    }
}
