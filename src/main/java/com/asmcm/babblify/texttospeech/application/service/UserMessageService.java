package com.asmcm.babblify.texttospeech.application.service;

import com.asmcm.babblify.texttospeech.application.model.UserMessage;
import com.asmcm.babblify.texttospeech.application.model.UserMessageResponse;
import com.asmcm.babblify.texttospeech.application.port.in.UserMessageUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserMessageService implements UserMessageUseCase {

    private final ChatGptMessageService chatGptMessageService;

    @Override
    public Mono<UserMessageResponse> sendMessage(UserMessage message) {
         return chatGptMessageService.sendMessage(message)
                .map(createCompletionResponseMessage -> UserMessageResponse.builder()
                        .content(createCompletionResponseMessage.getChoices().get(0).getMessage().getContent()).build());
    }
}
