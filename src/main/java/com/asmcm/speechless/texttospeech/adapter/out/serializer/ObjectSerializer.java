package com.asmcm.speechless.texttospeech.adapter.out.serializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import org.openapitools.jackson.nullable.JsonNullable;

import java.io.IOException;

public class ObjectSerializer extends JsonSerializer<JsonNullable<Object>> {

    @Override
    public void serialize(JsonNullable<Object> value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        if (value.isPresent()) {
            gen.writeObject(value.get());
        } else {
            gen.writeNull();
        }
    }
}