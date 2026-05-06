package ht.mbds.buissereth.tp2webbuissereth.services;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import ht.mbds.buissereth.tp2webbuissereth.llm.Assistant;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;

@Dependent
public class LlmInteraction {

    private Assistant assistant;
    private ChatMemory chatMemory;
    private String systemRole;

    @PostConstruct
    public void init() {
        String apiKey = System.getenv("GOOGLE_AI_GEMINI_API_KEY");

        var model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-2.5-flash")
                .build();

        this.chatMemory = MessageWindowChatMemory.withMaxMessages(10);

        this.assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();
    }

    public void setSystemRole(String role) {
        this.systemRole = role;
        this.chatMemory.clear(); // On vide la mémoire car le contexte change
        this.chatMemory.add(SystemMessage.from(role));
    }

    public String envoyer(String question) {
        return assistant.chat(question);
    }
}