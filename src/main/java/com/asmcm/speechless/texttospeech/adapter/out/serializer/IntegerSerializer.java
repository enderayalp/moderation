package com.asmcm.speechless.texttospeech.adapter.out.serializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import org.openapitools.jackson.nullable.JsonNullable;

import java.io.IOException;

public class IntegerSerializer extends JsonSerializer<JsonNullable<Integer>> {

    @Override
    public void serialize(JsonNullable<Integer> value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        if (value.isPresent()) {
            gen.writeNumber(value.get());
        } else {
            gen.writeNull();
        }
    }
}