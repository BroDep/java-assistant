package com.denmonster.assistant.bot;

import com.denmonster.assistant.service.Assistant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Slf4j
@Component
public class TelegramBotService extends TelegramLongPollingBot {

    private final Assistant assistant;
    private final String botUsername;

    // Временная заглушка. После первого запуска посмотри в логи, увидишь свой ID, и впиши его сюда или в application.yaml
    // Либо реализуй логику "вайтлиста" в БД.
    private static final long ALLOWED_USER_ID = 0; // 0 = отключено (отвечает всем, опасно!)

    public TelegramBotService(@Value("${telegram.bot.token}") String botToken,
                              @Value("${telegram.bot.username}") String botUsername,
                              Assistant assistant) {
        super(botToken);
        this.botUsername = botUsername;
        this.assistant = assistant;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();
            long userId = update.getMessage().getFrom().getId();
            String userName = update.getMessage().getFrom().getUserName();

            log.info("Received message from UserID: {}, UserName: {}: {}", userId, userName, messageText);

            // Security Check (Раскомментируй, когда узнаешь свой ID)
            /*
            if (ALLOWED_USER_ID != 0 && userId != ALLOWED_USER_ID) {
                sendMsg(chatId, "Access denied. I don't know you.");
                return;
            }
            */

            try {
                // Отправляем индикатор "печатает..." (опционально, но приятно)
                // execute(new SendChatAction(String.valueOf(chatId), "typing"));

                // Спрашиваем ИИ
                String response = assistant.chat(messageText);

                // Отправляем ответ
                sendMsg(chatId, response);

            } catch (Exception e) {
                log.error("Error processing message", e);
                sendMsg(chatId, "Sorry, I encountered an error: " + e.getMessage());
            }
        }
    }

    private void sendMsg(long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(text);
        message.enableMarkdown(true); // Gemini любит Markdown

        try {
            execute(message);
        } catch (TelegramApiException e) {
            log.error("Failed to send message", e);
        }
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }
}
