package io.Simpl.SimplNewsBot.entrypoints.telegram.config;

import io.Simpl.SimplNewsBot.entrypoints.telegram.TelegramBot;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

/**
 * Класс для инициализации Telegram-бота
 */
@Component
@RequiredArgsConstructor
public class Initializer {

    private final TelegramBot telegramBot;

    /**
     * Инициализировать Telegram-бота
     */
    @PostConstruct
    public void init() throws TelegramApiException {

        TelegramBotsApi telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);

        try{

            telegramBotsApi.registerBot(telegramBot);

        } catch (TelegramApiException exception) {

            throw new TelegramApiException("Ошибка при запуске конфигурации");

        }
    }

}
