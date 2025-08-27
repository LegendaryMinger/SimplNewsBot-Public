package io.Simpl.SimplNewsBot.entrypoints.telegram;

import io.Simpl.SimplNewsBot.entrypoints.telegram.config.Config;
import io.Simpl.SimplNewsBot.entrypoints.telegram.config.UpdateReceivedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Класс для запуска Telegram-бота в сети
 */
@Component
@RequiredArgsConstructor
public class TelegramBot extends TelegramLongPollingBot {

    private final Config config;

    private final ApplicationEventPublisher eventPublisher;

    /**
     * Получить наименование Telegram-бота
     */
    @Override
    public String getBotUsername() {

        return config.getName();

    }

    /**
     * Получить токен Telegram-бота
     */
    @Override
    public String getBotToken() {

        return config.getToken();

    }

    /**
     * Обработать событие от Telegram-бота
     */
    @Override
    public void onUpdateReceived(Update update) {

        try {

            eventPublisher.publishEvent(new UpdateReceivedEvent(this, update));

        } catch (Exception exception) {

            System.out.println("Внутренняя ошибка Telegram");

        }

    }

}
