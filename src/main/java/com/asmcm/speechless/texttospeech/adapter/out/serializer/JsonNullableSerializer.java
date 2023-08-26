package com.asmcm.speechless.texttospeech.adapter.out.serializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import org.openapitools.jackson.nullable.JsonNullable;

import java.io.IOException;

public class JsonNullableSerializer extends JsonSerializer<JsonNullable<?>> {

    @Override
    public void serialize(JsonNullable<?> value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        if (value.isPresent()) {
            Object obj = value.get();
            if (obj instanceof Number) {
                gen.writeNumber(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                gen.writeString((String) obj);
            } else {
                gen.writeObject(obj);
            }
        } else {
            gen.writeNull();
        }
    }
    @Override
    public boolean isEmpty(SerializerProvider provider, JsonNullable<?> value) {
        return !value.isPresent();
    }
}
