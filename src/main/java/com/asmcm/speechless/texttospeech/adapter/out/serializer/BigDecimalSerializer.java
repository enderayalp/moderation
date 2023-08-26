package com.asmcm.speechless.texttospeech.adapter.out.serializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import org.openapitools.jackson.nullable.JsonNullable;

import java.io.IOException;
import java.math.BigDecimal;

public class BigDecimalSerializer extends JsonSerializer<JsonNullable<BigDecimal>> {

    @Override
    public void serialize(JsonNullable<BigDecimal> value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        if (value.isPresent()) {
            gen.writeNumber(value.get());
        } else {
            gen.writeNull();
        }
    }
}