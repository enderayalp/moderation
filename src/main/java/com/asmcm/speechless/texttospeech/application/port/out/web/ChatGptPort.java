package com.asmcm.speechless.texttospeech.application.port.out.web;

import org.openapitools.model.CreateChatCompletionResponse;
import reactor.core.publisher.Mono;

public interface ChatGptPort {
    Mono<CreateChatCompletionResponse> sendMessage(String message);
}
