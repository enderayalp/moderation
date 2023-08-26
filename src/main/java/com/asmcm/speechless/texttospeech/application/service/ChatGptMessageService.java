package com.asmcm.speechless.texttospeech.application.service;

import com.asmcm.speechless.texttospeech.application.model.UserMessage;
import com.asmcm.speechless.texttospeech.application.port.out.web.ChatGptPort;
import lombok.RequiredArgsConstructor;
import org.openapitools.model.CreateChatCompletionResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ChatGptMessageService {

    private final ChatGptPort chatGptPort;

    public Mono<CreateChatCompletionResponse> sendMessage(UserMessage userMessage) {
        return chatGptPort.sendMessage(userMessage.getContent());
    }
}
