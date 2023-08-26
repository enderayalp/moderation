package com.asmcm.speechless.texttospeech.adapter.out.serializer;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import org.openapitools.jackson.nullable.JsonNullable;

public abstract class IgnoreFieldsMixIn {
  @JsonSerialize(using = JsonNullableSerializer.class)
  private JsonNullable<?> fieldToIgnore;
}