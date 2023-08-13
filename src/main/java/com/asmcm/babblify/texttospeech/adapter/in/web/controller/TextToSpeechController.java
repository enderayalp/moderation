package com.asmcm.babblify.texttospeech.adapter.in.web.controller;

import com.asmcm.babblify.texttospeech.adapter.in.web.model.UserMessageRequest;
import com.asmcm.babblify.texttospeech.application.model.UserMessage;
import com.asmcm.babblify.texttospeech.application.model.UserMessageServiceResponse;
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
    Mono<ResponseEntity<UserMessageServiceResponse>> sendMessage(@RequestBody UserMessageRequest messageRequest) {
        UserMessage userMessage = UserMessage.builder().content(messageRequest.getContent()).build();

        return userMessageService.sendMessage(userMessage)
                .map(userMessageServiceResponse -> ResponseEntity.ok().body(
                        UserMessageServiceResponse.builder()
                                .content(userMessageServiceResponse.getContent())
                                .audio(userMessageServiceResponse.getAudio()).build()))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

}
