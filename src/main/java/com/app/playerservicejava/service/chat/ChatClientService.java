package com.app.playerservicejava.service.chat;

import io.github.ollama4j.Ollama;
import io.github.ollama4j.exceptions.OllamaException;
import io.github.ollama4j.models.generate.OllamaGenerateRequest;
import io.github.ollama4j.models.generate.OllamaGenerateResponseModel;
import io.github.ollama4j.models.generate.OllamaGenerateStreamObserver;
import io.github.ollama4j.models.generate.OllamaGenerateTokenHandler;
import io.github.ollama4j.models.response.Model;
import io.github.ollama4j.models.response.OllamaResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import io.github.ollama4j.utils.OptionsBuilder;
import io.github.ollama4j.utils.PromptBuilder;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

@Service
public class ChatClientService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ChatClientService.class);

    @Autowired
    private Ollama ollamaAPI;

    public List<Model> listModels() throws OllamaException, IOException, URISyntaxException, InterruptedException {
        List<Model> models = ollamaAPI.listModels();
        return models;
    }

    public String chat() throws OllamaException, IOException, InterruptedException {
        String model = "tinyllama";

        OllamaGenerateRequest request = OllamaGenerateRequest.builder()
            .withModel(model)
            .withPrompt("Recite a haiku about recursion.")
            .build();

        OllamaGenerateStreamObserver streamObserver = new OllamaGenerateStreamObserver(
            new OllamaGenerateTokenHandler() {
                @Override
                public void accept(String message) {
                }
            },
            new OllamaGenerateTokenHandler() {
                @Override
                public void accept(String message) {
                }
            }
        );
        OllamaResult response = ollamaAPI.generate(request, streamObserver);

        return response.getResponse();
    }

}
