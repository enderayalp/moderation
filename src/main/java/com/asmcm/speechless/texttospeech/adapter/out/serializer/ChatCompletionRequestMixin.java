package com.asmcm.speechless.texttospeech.adapter.out.serializer;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import org.openapitools.jackson.nullable.JsonNullable;

import java.math.BigDecimal;

public class ChatCompletionRequestMixin {
    @JsonSerialize(using = BigDecimalSerializer.class)
    public JsonNullable<BigDecimal> temperature;
    @JsonSerialize(using = JsonNullableSerializer.class)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public JsonNullable<BigDecimal> topP;

    @JsonSerialize(using = JsonNullableSerializer.class)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public JsonNullable<IntegerSerializer> n;

    @JsonSerialize(using = JsonNullableSerializer.class)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public JsonNullable<BooleanSerializer> stream;

    @JsonSerialize(using = JsonNullableSerializer.class)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public JsonNullable<BigDecimal> presencePenalty;

    @JsonSerialize(using = JsonNullableSerializer.class)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public JsonNullable<BigDecimal> frequencyPenalty;

    @JsonSerialize(using = JsonNullableSerializer.class)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public JsonNullable<BigDecimal> logitBias;
}