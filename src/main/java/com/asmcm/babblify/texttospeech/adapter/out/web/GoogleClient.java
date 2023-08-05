package com.asmcm.babblify.texttospeech.adapter.out.web;

import com.asmcm.babblify.texttospeech.application.port.out.web.GooglePort;
import reactor.core.publisher.Mono;

public class GoogleClient implements GooglePort {

    @Override
    public Mono<Object> sendMessage(String message) {
        return null;
    }
}
