package com.asmcm.babblify.texttospeech.application.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserMessageServiceResponse {
    private final String content;
    private final byte[] audio;
}
