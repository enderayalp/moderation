package com.asmcm.speechless.texttospeech.adapter.out.web;

import com.asmcm.speechless.texttospeech.application.port.out.web.GooglePort;
import com.google.api.gax.core.FixedCredentialsProvider;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.texttospeech.v1.*;
import com.google.protobuf.ByteString;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

@RequiredArgsConstructor
@Component
public class GoogleClient implements GooglePort {

    private final ResourceLoader resourceLoader;

    @SneakyThrows
    @Override
    public Mono<byte[]> sendMessage(String message) {
        return Mono.fromCallable(() -> {
            Resource resource = resourceLoader.getResource("classpath:/speechapi.json");
            GoogleCredentials credentials = GoogleCredentials.fromStream(resource.getInputStream());

            TextToSpeechSettings textToSpeechSettings = TextToSpeechSettings.newBuilder()
                    .setCredentialsProvider(FixedCredentialsProvider.create(credentials))
                    .build();
            try (TextToSpeechClient textToSpeechClient = TextToSpeechClient.create(textToSpeechSettings)) {
                // Set the text input to be synthesized
                SynthesisInput input = SynthesisInput.newBuilder().setText(message).build();

                // Build the voice request, select the language code ("en-US") and the ssml voice gender
                // ("neutral")
                VoiceSelectionParams voice =
                        VoiceSelectionParams.newBuilder()
                                .setLanguageCode("en-US")
                                .setName("en-US-Neural2-C")
                                .setSsmlGender(SsmlVoiceGender.FEMALE)
                                .build();

                // Select the type of audio file you want returned
                AudioConfig audioConfig =
                        AudioConfig.newBuilder()
                                .setPitch(0.35)
                                .setSpeakingRate(0.95)
                                //.setAudioEncoding(AudioEncoding.LINEAR16)
                                .setAudioEncoding(AudioEncoding.MP3).build();

                // Perform the text-to-speech request on the text input with the selected voice parameters and
                // audio file type
                SynthesizeSpeechResponse response =
                        textToSpeechClient.synthesizeSpeech(input, voice, audioConfig);

                // Get the audio contents from the response
                ByteString audioContents = response.getAudioContent();

                // Write the response to the output file.
                try (OutputStream out = new FileOutputStream("output.mp3")) {
                    out.write(audioContents.toByteArray());
                    System.out.println("Audio content written to file \"output.mp3\"");
                }
                // Return the audio content as a byte array
                return audioContents.toByteArray(); // Dies ist der fehlende Return-Statement
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }).subscribeOn(Schedulers.boundedElastic()); // Führt die Arbeit auf einem anderen Thread aus
    }

}
