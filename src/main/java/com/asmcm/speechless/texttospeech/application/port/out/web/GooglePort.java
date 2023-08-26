package com.asmcm.speechless.texttospeech.application.port.out.web;

import reactor.core.publisher.Mono;

public interface GooglePort {
    Mono<byte[]> sendMessage(String message);
}
