package com.asmcm.speechless.texttospeech.adapter.in.web.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserMessageRequest {
    private final String content;
    private final byte[] audio;
}
