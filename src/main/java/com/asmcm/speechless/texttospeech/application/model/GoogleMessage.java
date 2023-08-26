package com.asmcm.speechless.texttospeech.application.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class GoogleMessage {
    private final String content;
}
