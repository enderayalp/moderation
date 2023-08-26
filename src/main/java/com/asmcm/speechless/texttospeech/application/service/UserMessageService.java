package com.asmcm.speechless.texttospeech.application.service;

import com.asmcm.speechless.texttospeech.application.model.GoogleMessage;
import com.asmcm.speechless.texttospeech.application.model.UserMessage;
import com.asmcm.speechless.texttospeech.application.model.UserMessageServiceResponse;
import com.asmcm.speechless.texttospeech.application.port.in.UserMessageUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserMessageService implements UserMessageUseCase {

    private final ChatGptMessageService chatGptMessageService;
    private final GoogleSpeechMessageService googleSpeechMessageService;

    @Override
    public Mono<UserMessageServiceResponse> sendMessage(UserMessage userMessage) {
        return chatGptMessageService.sendMessage(userMessage)
                .map(createCompletionResponseMessage -> UserMessageServiceResponse.builder()
                        .content(createCompletionResponseMessage.getChoices().get(0).getMessage().getContent()).build())
                .flatMap(userMessageServiceResponse ->
                        googleSpeechMessageService.sendMessage(GoogleMessage.builder().content(userMessageServiceResponse.getContent()).build())
                                .map(audioBytes -> UserMessageServiceResponse.builder().content(userMessageServiceResponse.getContent()).audio(audioBytes).build())
                );
    }
}
