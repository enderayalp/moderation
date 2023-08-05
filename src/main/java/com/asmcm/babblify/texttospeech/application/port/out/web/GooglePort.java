package com.asmcm.babblify.texttospeech.application.port.out.web;

import reactor.core.publisher.Mono;

public interface GooglePort {
    Mono<Object> sendMessage(String message);
}
