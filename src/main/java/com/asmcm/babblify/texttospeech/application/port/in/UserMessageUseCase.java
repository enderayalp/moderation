package com.asmcm.babblify.texttospeech.application.port.in;

import com.asmcm.babblify.texttospeech.application.model.UserMessage;
import com.asmcm.babblify.texttospeech.application.model.UserMessageResponse;
import reactor.core.publisher.Mono;

public interface UserMessageUseCase {
    Mono<UserMessageResponse> sendMessage(UserMessage message);
}
