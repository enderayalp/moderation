package com.asmcm.babblify.texttospeech.adapter.in.web.controller;

import com.asmcm.babblify.texttospeech.adapter.in.web.model.UserMessageRequest;
import com.asmcm.babblify.texttospeech.application.model.UserMessage;
import com.asmcm.babblify.texttospeech.application.model.UserMessageResponse;
import com.asmcm.babblify.texttospeech.application.service.UserMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import reactor.core.publisher.Mono;

@Controller
@RequiredArgsConstructor
@RequestMapping("/messages")
public class TextToSpeechController {

    private final UserMessageService userMessageService;

    @PostMapping
    Mono<ResponseEntity<UserMessageResponse>> sendMessage(@RequestBody UserMessageRequest messageRequest){
        UserMessage message = UserMessage.builder().content(messageRequest.getContent()).build();
        Mono<UserMessageResponse> response = userMessageService.sendMessage(message);

        return response.map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

}
