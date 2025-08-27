package io.Simpl.SimplNewsBot.interfaces;

import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Общий интерфейс для обработчиков команд
 */
public interface ICommandHandler {

    /**
     * Привязать команду
     */
    String getCommand();

    /**
     * Обработать команду
     */
    void handle(Long chatId, String messageText, Update update);

}
