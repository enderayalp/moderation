package com.asmcm.babblify.texttospeech.adapter.in.web.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserMessage {
    private final String content;
}
