package com.asmcm.babblify.texttospeech.application.port.in;

import com.asmcm.babblify.texttospeech.application.model.UserMessage;
import com.asmcm.babblify.texttospeech.application.model.UserMessageServiceResponse;
import reactor.core.publisher.Mono;

public interface UserMessageUseCase {
    Mono<UserMessageServiceResponse> sendMessage(UserMessage userMessage);
}
