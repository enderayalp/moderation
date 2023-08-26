package com.asmcm.speechless.texttospeech.application.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserMessage {
    private final String content;
}
