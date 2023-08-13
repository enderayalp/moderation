package com.asmcm.babblify.texttospeech.application.service;

import com.asmcm.babblify.texttospeech.application.model.GoogleMessage;
import com.asmcm.babblify.texttospeech.application.port.out.web.GooglePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class GoogleSpeechMessageService {

    private final GooglePort googlePort;

    public Mono<byte[]> sendMessage(GoogleMessage message) {
        return googlePort.sendMessage(message.getContent());
    }
}
