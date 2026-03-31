package com.denmonster.assistant.config;

import com.denmonster.assistant.service.Assistant;
import com.denmonster.assistant.service.tools.TimeTool;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AssistantConfig {

    @Bean
    Assistant assistant(ChatLanguageModel chatLanguageModel, TimeTool timeTool, com.denmonster.assistant.service.tools.note.NoteTool noteTool) {
        return AiServices.builder(Assistant.class)
                .chatLanguageModel(chatLanguageModel)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(20))
                .tools(timeTool, noteTool) // Added noteTool here
                .systemMessage("You are a helpful personal AI assistant running on a Linux server. " +
                        "You help your owner (Den) with tasks, notes, and technical questions. " +
                        "You have access to tools (like checking time). Use them when appropriate. " +
                        "Be concise, professional, but friendly.")
                .build();
    }
}
