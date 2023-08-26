package com.asmcm.speechless.texttospeech.adapter.out.web;


import com.asmcm.speechless.texttospeech.adapter.out.serializer.ChatCompletionRequestMixin;
import com.asmcm.speechless.texttospeech.application.port.out.web.ChatGptPort;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.openapitools.api.ChatApi;
import org.openapitools.jackson.nullable.JsonNullable;
import org.openapitools.model.ChatCompletionRequestMessage;
import org.openapitools.model.CreateChatCompletionRequest;
import org.openapitools.model.CreateChatCompletionResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.List;

@Component
public class ChatGptClient implements ChatGptPort, ChatApi {
    private final WebClient webClient;

    @Value("${moderation.chat-gpt.bearer-token}")
    private String bearerToken;

    @Value("${moderation.chat-gpt.baseUrl}")
    private String baseUrl;

    @Value("${moderation.chat-gpt.uri}")
    private String uri;


    public ChatGptClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .filter(logRequest())
                .build();
    }

    @SneakyThrows
    public Mono<CreateChatCompletionResponse> sendMessage(String message) {

        CreateChatCompletionRequest createChatCompletionRequest = new CreateChatCompletionRequest();
        createChatCompletionRequest.setModel("gpt-3.5-turbo");
        createChatCompletionRequest.setTemperature(JsonNullable.of(BigDecimal.valueOf(0.7)));
        ChatCompletionRequestMessage verhaltensAnweisungAnChatgpt = new ChatCompletionRequestMessage();

        verhaltensAnweisungAnChatgpt.setRole(ChatCompletionRequestMessage.RoleEnum.SYSTEM);
        verhaltensAnweisungAnChatgpt.setContent("Du bist ein Sprachlehrer, und wir werden Smalltalk auf Englisch betreiben. Falls ich schwerwiegende grammatikalische Fehler mache, weise mich darauf hin. Ergänze deine Antwort mit einer fließenden Erklärung auf Deutsch, um mir zu helfen, den Fehler zu verstehen. Bitte achte nicht auf Rechtschreibfehler, sondern nur auf grammatikalische Fehler. Die Erklärung auf Deutsch sollte nicht einfach eine Übersetzung sein, sondern Teil einer nahtlosen Konversation.");

        ChatCompletionRequestMessage prompt = new ChatCompletionRequestMessage();
        prompt.setRole(ChatCompletionRequestMessage.RoleEnum.USER);
        prompt.setContent(message);

        createChatCompletionRequest.setMessages(List.of(verhaltensAnweisungAnChatgpt, prompt));

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.addMixIn(CreateChatCompletionRequest.class, ChatCompletionRequestMixin.class);
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);

        return webClient.post()
                .uri(baseUrl + uri)
                .headers(httpHeaders -> {
                    httpHeaders.setContentType(MediaType.APPLICATION_JSON);
                    httpHeaders.setBearerAuth(bearerToken);
                })
                .bodyValue(objectMapper.writeValueAsString(createChatCompletionRequest))
                .exchangeToMono(clientResponse -> {
                    HttpStatus httpStatus = clientResponse.statusCode();
                    if (httpStatus.is2xxSuccessful()) {
                        return clientResponse.bodyToMono(CreateChatCompletionResponse.class);
                    } else {
                        return clientResponse.bodyToMono(String.class)
                                .doOnNext(s -> System.err.println("Response from Open AI API " + s))
                                .then(Mono.error(new Exception("Error occurred while generating AI Message")));

                    }
                });

    }

    private ExchangeFilterFunction logRequest() {
        return ExchangeFilterFunction.ofRequestProcessor(clientRequest -> {
            // Loggen des Request-URLs und der Methode
            System.out.println("Request: " + clientRequest.method() + " " + clientRequest.url());
            // Loggen der Request-Header
            clientRequest.headers().forEach((name, values) -> values.forEach(value -> System.out.println(name + ": " + value)));
            return Mono.just(clientRequest);
        });
    }


}
