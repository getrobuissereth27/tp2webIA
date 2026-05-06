package ht.mbds.buissereth.tp2webbuissereth.llm;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.Dependent;
import java.io.Serializable;

@Dependent
public class LlmClient implements Serializable { // 1. AJOUT DE SERIALIZABLE

    // 2. AJOUT DE TRANSIENT : Ces objets seront recréés par @PostConstruct si besoin
    private transient Assistant assistant;
    private transient ChatMemory chatMemory;

    @PostConstruct
    public void init() {
        String apiKey = System.getenv("GEMINI_API_KEY");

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
        // Sécurité : si l'objet a été "passivé" et réveillé,
        // @PostConstruct (init) a normalement été rappelé.
        this.chatMemory.clear();
        this.chatMemory.add(SystemMessage.from(role));
    }

    public String envoyer(String question) {
        return assistant.chat(question);
    }
}