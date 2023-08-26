package com.asmcm.speechless.texttospeech.application.port.in;

import com.asmcm.speechless.texttospeech.application.model.UserMessage;
import com.asmcm.speechless.texttospeech.application.model.UserMessageServiceResponse;
import reactor.core.publisher.Mono;

public interface UserMessageUseCase {
    Mono<UserMessageServiceResponse> sendMessage(UserMessage userMessage);
}
